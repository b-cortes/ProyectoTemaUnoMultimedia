package com.example.proyectotema1briancortes

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.startActivity

class CallActivity : AppCompatActivity() {
    private lateinit var tvLlamada: TextView
    private lateinit var btnCall: ImageButton
    private lateinit var btnVolver: Button
    private var telefono: String = ""
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            call()
        } else {
            Toast.makeText(this, "Necesitas habilitar los permisos", Toast.LENGTH_LONG).show()
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_call)
        initEvent()
        showData()
    }
    private fun showData() {
        telefono = intent.getStringExtra("telefono") ?: ""
        val nombre = intent.getStringExtra("nombre")
        tvLlamada.text = "$nombre, vas a llamar al\n$telefono"
    }
    private fun initEvent() {
        tvLlamada = findViewById(R.id.tvLlamada)
        btnCall = findViewById(R.id.btnCall)
        btnVolver = findViewById(R.id.btnVolver)
        btnCall.setOnClickListener {
            requestPermissions()
        }
        btnVolver.setOnClickListener {
            finish()
        }
    }
    private fun requestPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (PermissionPhone()) {
                call()
            } else {
                requestPermissionLauncher.launch(Manifest.permission.CALL_PHONE)
            }
        } else {
            call()
        }
    }
    private fun PermissionPhone(): Boolean =
        ContextCompat.checkSelfPermission(this,
            Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED
    private fun call() {
        val intent = Intent(Intent.ACTION_CALL).apply {
            data = Uri.parse("tel:$telefono")
        }
        startActivity(intent)
    }
}
