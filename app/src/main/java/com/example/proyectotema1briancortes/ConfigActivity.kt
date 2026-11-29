package com.example.proyectotema1briancortes

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Calendar

class ConfigActivity : AppCompatActivity() {
    private lateinit var etNombre: EditText
    private lateinit var etTelefono: EditText
    private lateinit var spTiempo: Spinner
    private lateinit var rgDados: RadioGroup
    private lateinit var cbCarta: CheckBox
    private lateinit var cbVozLenta: CheckBox
    private lateinit var btnFecha: Button
    private lateinit var tvFecha: TextView
    private lateinit var btnGuardar: Button
    private lateinit var pbCarga: ProgressBar
    private lateinit var adapter: ArrayAdapter<String>
    private val scope = CoroutineScope(Dispatchers.Main)
    private var segundos = 1
    private var dia = 0
    private var mes = 0
    private var anio = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_config)
        initEvent()
        initAdapter()
        showData()
    }
    private fun initAdapter() {
        val tiempos = resources.getStringArray(R.array.tiempos)
        adapter = ArrayAdapter(this, R.layout.item_spinner, tiempos)
        adapter.setDropDownViewResource(R.layout.item_spinner)
        spTiempo.adapter = adapter
        spTiempo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                segundos = position + 1
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }
    }
    private fun showData() {
        val prefs = getSharedPreferences("config", MODE_PRIVATE)
        etNombre.setText(prefs.getString("nombre", ""))
        etTelefono.setText(prefs.getString("telefono", ""))
    }
    private fun initEvent() {
        etNombre = findViewById(R.id.etNombre)
        etTelefono = findViewById(R.id.etTelefono)
        spTiempo = findViewById(R.id.spTiempo)
        rgDados = findViewById(R.id.rgDados)
        cbCarta = findViewById(R.id.cbCarta)
        cbVozLenta = findViewById(R.id.cbVozLenta)
        btnFecha = findViewById(R.id.btnFecha)
        tvFecha = findViewById(R.id.tvFecha)
        btnGuardar = findViewById(R.id.btnGuardar)
        pbCarga = findViewById(R.id.pbCarga)
        btnFecha.setOnClickListener {
            showDatePicker()
        }
        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val telefono = etTelefono.text.toString().trim()
            if (telefono.isEmpty()) {
                Toast.makeText(this, "Tienes que poner un teléfono", Toast.LENGTH_LONG).show()
            } else if (dia == 0) {
                Toast.makeText(this, "Elige tu fecha de nacimiento", Toast.LENGTH_LONG).show()
            } else {
                val numDados = when (rgDados.checkedRadioButtonId) {
                    R.id.rbUnDado -> 1
                    R.id.rbDosDados -> 2
                    else -> 3
                }
                val prefs = getSharedPreferences("config", MODE_PRIVATE)
                prefs.edit()
                    .putString("nombre", nombre)
                    .putString("telefono", telefono)
                    .apply()
                loadAndGo(nombre, telefono, numDados)
            }
        }
    }
    private fun showDatePicker() {
        val calendario = Calendar.getInstance()
        val dialogo = DatePickerDialog(this,
            { _, year, month, dayOfMonth ->
                dia = dayOfMonth
                mes = month + 1
                anio = year
                tvFecha.text = "$dia/$mes/$anio"
            },
            calendario.get(Calendar.YEAR) - 18,
            calendario.get(Calendar.MONTH),
            calendario.get(Calendar.DAY_OF_MONTH))
        dialogo.datePicker.maxDate = System.currentTimeMillis()
        dialogo.show()
    }
    private fun loadAndGo(nombre: String, telefono: String, numDados: Int) {
        btnGuardar.isEnabled = false
        pbCarga.progress = 0
        pbCarga.visibility = View.VISIBLE
        scope.launch {
            for (i in 1..100) {
                delay(30)
                pbCarga.progress = i
            }
            val intent = Intent(this@ConfigActivity, MainActivity::class.java).apply {
                putExtra("nombre", nombre)
                putExtra("telefono", telefono)
                putExtra("segundos", segundos)
                putExtra("numDados", numDados)
                putExtra("mostrarCarta", cbCarta.isChecked)
                putExtra("vozLenta", cbVozLenta.isChecked)
                putExtra("dia", dia)
                putExtra("mes", mes)
                putExtra("anio", anio)
            }
            startActivity(intent)
            pbCarga.visibility = View.GONE
            btnGuardar.isEnabled = true
        }
    }
    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
    }
}
