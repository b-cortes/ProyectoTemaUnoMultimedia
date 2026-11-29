package com.example.proyectotema1briancortes

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class DadosActivity : AppCompatActivity() {
    private lateinit var btnTirar: ImageButton
    private lateinit var imgDado1: ImageView
    private lateinit var imgDado2: ImageView
    private lateinit var imgDado3: ImageView
    private lateinit var imgCarta: ImageView
    private lateinit var tvResultado: TextView
    private lateinit var btnVolver: Button
    private val scope = CoroutineScope(Dispatchers.Main)
    private var suma = 0
    private var jugando = false
    private var segundos = 1
    private var numDados = 3
    private var mostrarCarta = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dados)
        initEvent()
        showData()
    }
    private fun showData() {
        segundos = intent.getIntExtra("segundos", 1)
        numDados = intent.getIntExtra("numDados", 3)
        mostrarCarta = intent.getBooleanExtra("mostrarCarta", true)
        tvResultado.visibility = View.INVISIBLE
        imgCarta.visibility = View.GONE
        if (numDados < 3) imgDado3.visibility = View.GONE
        if (numDados < 2) imgDado2.visibility = View.GONE
    }
    private fun initEvent() {
        btnTirar = findViewById(R.id.btnTirar)
        imgDado1 = findViewById(R.id.imgDado1)
        imgDado2 = findViewById(R.id.imgDado2)
        imgDado3 = findViewById(R.id.imgDado3)
        imgCarta = findViewById(R.id.imgCarta)
        tvResultado = findViewById(R.id.tvResultado)
        btnVolver = findViewById(R.id.btnVolver)
        btnTirar.setOnClickListener {
            if (!jugando) {
                game()
            }
        }
        btnVolver.setOnClickListener {
            finish()
        }
    }
    private fun game() {
        jugando = true
        tvResultado.visibility = View.INVISIBLE
        imgCarta.visibility = View.GONE
        scope.launch {
            repeat(5) {
                delay(segundos * 1000L)
                throwDados()
            }
            delay(1000)
            viewResult()
            jugando = false
        }
    }
    private fun throwDados() {
        val dados = arrayOf(imgDado1, imgDado2, imgDado3)
        suma = 0
        for (i in 0 until numDados) {
            val numero = (1..6).random()
            suma += numero
            selectView(dados[i], numero)
        }
    }
    private fun selectView(imgV: ImageView, v: Int) {
        when (v) {
            1 -> imgV.setImageResource(R.drawable.dado1)
            2 -> imgV.setImageResource(R.drawable.dado2)
            3 -> imgV.setImageResource(R.drawable.dado3)
            4 -> imgV.setImageResource(R.drawable.dado4)
            5 -> imgV.setImageResource(R.drawable.dado5)
            6 -> imgV.setImageResource(R.drawable.dado6)
        }
    }
    private fun viewResult() {
        tvResultado.text = suma.toString()
        tvResultado.visibility = View.VISIBLE
        if (mostrarCarta) {
            showCarta()
        }
    }
    private fun showCarta() {
        val maximo = numDados * 6
        val porcentaje = suma * 100 / maximo
        when {
            porcentaje >= 80 -> imgCarta.setImageResource(R.drawable.carta_buena)
            porcentaje >= 50 -> imgCarta.setImageResource(R.drawable.carta_media)
            else -> imgCarta.setImageResource(R.drawable.carta_mala)
        }
        imgCarta.visibility = View.VISIBLE
    }
    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
    }
}
