package com.example.proyectotema1briancortes

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class ChistesActivity : AppCompatActivity() {
    private lateinit var tvChiste: TextView
    private lateinit var pbChistes: ProgressBar
    private lateinit var btnChiste: Button
    private lateinit var btnVolver: Button
    private lateinit var textToSpeech: TextToSpeech
    private val scope = CoroutineScope(Dispatchers.Main)
    private val MYTAG = "LOGCAT"
    private val TOUCH_MAX_TIME = 500
    private var touchLastTime: Long = 0
    private var nombre: String? = null
    private var vozLenta = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chistes)
        initEvent()
        showData()
        configureTextToSpeech()
        loadVoice()
    }
    private fun showData() {
        nombre = intent.getStringExtra("nombre")
        vozLenta = intent.getBooleanExtra("vozLenta", false)
    }
    private fun configureTextToSpeech() {
        textToSpeech = TextToSpeech(applicationContext) {
            if (it != TextToSpeech.ERROR) {
                textToSpeech.language = Locale.forLanguageTag("es-ES")
                if (vozLenta) {
                    textToSpeech.setSpeechRate(0.7f)
                } else {
                    textToSpeech.setSpeechRate(1.0f)
                }
                Log.i(MYTAG, "Sin problemas en la configuración TextToSpeech")
            } else {
                Log.i(MYTAG, "Error en la configuración TextToSpeech")
            }
        }
    }
    private fun loadVoice() {
        pbChistes.visibility = View.VISIBLE
        btnChiste.visibility = View.GONE
        scope.launch {
            delay(2500)
            pbChistes.visibility = View.GONE
            btnChiste.visibility = View.VISIBLE
            speak("Hola $nombre, pulsa dos veces el botón para escuchar un chiste")
        }
    }
    private fun initEvent() {
        tvChiste = findViewById(R.id.tvChiste)
        pbChistes = findViewById(R.id.pbChistes)
        btnChiste = findViewById(R.id.btnChiste)
        btnVolver = findViewById(R.id.btnVolver)
        btnChiste.setOnClickListener {
            val currentTime = System.currentTimeMillis()
            if (currentTime - touchLastTime < TOUCH_MAX_TIME) {
                tellJoke()
            } else {
                speak("Botón para escuchar un chiste")
            }
            touchLastTime = currentTime
        }
        btnVolver.setOnClickListener {
            finish()
        }
    }
    private fun tellJoke() {
        val chiste = Chistes.lista.random()
        tvChiste.text = chiste
        speak(chiste)
    }
    private fun speak(texto: String) {
        textToSpeech.speak(texto, TextToSpeech.QUEUE_FLUSH, null, null)
    }
    override fun onDestroy() {
        if (::textToSpeech.isInitialized) {
            textToSpeech.stop()
            textToSpeech.shutdown()
        }
        scope.cancel()
        super.onDestroy()
    }
}
