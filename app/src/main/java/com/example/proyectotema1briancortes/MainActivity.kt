package com.example.proyectotema1briancortes

import android.content.Intent
import android.os.Bundle
import android.provider.AlarmClock
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {
    private lateinit var btnLlamada: ImageButton
    private lateinit var btnUrl: ImageButton
    private lateinit var btnAlarma: ImageButton
    private lateinit var btnCompartir: ImageButton
    private lateinit var btnDados: ImageButton
    private lateinit var btnChistes: ImageButton
    private lateinit var btnConfig: ImageButton
    private lateinit var tvTitulo: TextView
    private lateinit var tvEdad: TextView
    private var nombre: String? = null
    private var telefono: String? = null
    private var segundos = 1
    private var numDados = 3
    private var mostrarCarta = true
    private var vozLenta = false
    private var dia = 1
    private var mes = 1
    private var anio = 2000
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initEvent()
        showData()
    }
    private fun showData() {
        nombre = intent.getStringExtra("nombre")
        telefono = intent.getStringExtra("telefono")
        segundos = intent.getIntExtra("segundos", 1)
        numDados = intent.getIntExtra("numDados", 3)
        mostrarCarta = intent.getBooleanExtra("mostrarCarta", true)
        vozLenta = intent.getBooleanExtra("vozLenta", false)
        dia = intent.getIntExtra("dia", 1)
        mes = intent.getIntExtra("mes", 1)
        anio = intent.getIntExtra("anio", 2000)
        tvTitulo.text = "Bienvenido, $nombre"
        tvEdad.text = calculateAge()
    }
    private fun calculateAge(): String {
        val hoy = Calendar.getInstance()
        val diaHoy = hoy.get(Calendar.DAY_OF_MONTH)
        val mesHoy = hoy.get(Calendar.MONTH) + 1
        var edad = hoy.get(Calendar.YEAR) - anio
        if (mesHoy < mes || (mesHoy == mes && diaHoy < dia)) {
            edad--
        }
        return "Tienes $edad años"
    }
    private fun initEvent() {
        btnLlamada = findViewById(R.id.btnLlamada)
        btnUrl = findViewById(R.id.btnUrl)
        btnAlarma = findViewById(R.id.btnAlarma)
        btnCompartir = findViewById(R.id.btnCompartir)
        btnDados = findViewById(R.id.btnDados)
        btnChistes = findViewById(R.id.btnChistes)
        btnConfig = findViewById(R.id.btnConfig)
        tvTitulo = findViewById(R.id.tvTitulo)
        tvEdad = findViewById(R.id.tvEdad)
        btnLlamada.setOnClickListener {
            val intent = Intent(this, CallActivity::class.java).apply {
                putExtra("telefono", telefono)
                putExtra("nombre", nombre)
            }
            startActivity(intent)
        }
        btnUrl.setOnClickListener {
            val intent = Intent(this, UrlActivity::class.java).apply {
                putExtra("nombre", nombre)
            }
            startActivity(intent)
        }
        btnAlarma.setOnClickListener {
            val calendario = Calendar.getInstance()
            calendario.add(Calendar.MINUTE, 2)
            val intent = Intent(AlarmClock.ACTION_SET_ALARM).apply {
                putExtra(AlarmClock.EXTRA_HOUR, calendario.get(Calendar.HOUR_OF_DAY))
                putExtra(AlarmClock.EXTRA_MINUTES, calendario.get(Calendar.MINUTE))
                putExtra(AlarmClock.EXTRA_MESSAGE, "Alarma de Brian - Práctica PMDM")
            }
            startActivity(intent)
            Toast.makeText(this, "Alarma puesta para dentro de 2 minutos", Toast.LENGTH_LONG).show()
        }
        btnCompartir.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Mira la app que he hecho en PMDM - Brian Cortés")
            }
            startActivity(Intent.createChooser(intent, "Compartir con..."))
        }
        btnDados.setOnClickListener {
            val intent = Intent(this, DadosActivity::class.java).apply {
                putExtra("nombre", nombre)
                putExtra("segundos", segundos)
                putExtra("numDados", numDados)
                putExtra("mostrarCarta", mostrarCarta)
            }
            startActivity(intent)
        }
        btnChistes.setOnClickListener {
            val intent = Intent(this, ChistesActivity::class.java).apply {
                putExtra("nombre", nombre)
                putExtra("vozLenta", vozLenta)
            }
            startActivity(intent)
        }
        btnConfig.setOnClickListener {
            val intent = Intent(this, ConfigActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            startActivity(intent)
        }
    }
}
