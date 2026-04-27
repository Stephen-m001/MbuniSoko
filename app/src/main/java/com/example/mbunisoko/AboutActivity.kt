package com.example.mbunisoko

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutActivity : AppCompatActivity() {
    // declare TTS varialble
    lateinit var tts : TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // find views
        val abouttxt = findViewById<TextView>(R.id.abouttxt)
        val speakbtn = findViewById<Button>(R.id.btn_speak)

//        crate tts object check if  tts is available and set the language to use
        tts= TextToSpeech(this){
//            if tts is available
            if (it== TextToSpeech.SUCCESS){
                tts.language = Locale.US
            }
        }

//        click listener
        speakbtn.setOnClickListener {
            val text = abouttxt.text.toString()
//            ask the tts object to speak from the abouttxt
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null,null )
        }


    }
    // stop  the tts from speaking when app is closed or destroyed or kil
    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }



}