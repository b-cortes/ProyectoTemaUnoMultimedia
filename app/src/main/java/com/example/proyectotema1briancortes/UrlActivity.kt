package com.example.proyectotema1briancortes

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat.startActivity
class UrlActivity : AppCompatActivity() {
    private lateinit var tvUrl: TextView
    private lateinit var etUrl: EditText
    private lateinit var btnIr: Button
    private lateinit var btnVolverUrl: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_url)
        initEvent()
        showData()
    }
    private fun showData() {
        tvUrl.text = "¿A dónde quieres ir?"
    }
    private fun initEvent() {
        tvUrl = findViewById(R.id.tvUrl)
        etUrl = findViewById(R.id.etUrl)
        btnIr = findViewById(R.id.btnIr)
        btnVolverUrl = findViewById(R.id.btnVolverUrl)
        btnIr.setOnClickListener {
            var url = etUrl.text.toString().trim()
            if (url.isEmpty()) {
                Toast.makeText(this, "Escribe una dirección web", Toast.LENGTH_LONG).show()
            } else {
                if (!url.startsWith("http")) {
                    url = "https://$url"
                }
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse(url)
                }
                startActivity(intent)
            }
        }
        btnVolverUrl.setOnClickListener {
            finish()
        }
    }
}
