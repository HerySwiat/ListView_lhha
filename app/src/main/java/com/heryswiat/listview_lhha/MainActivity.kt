package com.heryswiat.listview_lhha

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val datos = arrayOf(
            arrayOf(R.drawable.ic_launcher_foreground.toString(), "juan", "nivel1"),
            arrayOf(R.drawable.ic_launcher_foreground.toString(), "juan", "nivel3"),
            arrayOf(R.drawable.ic_launcher_foreground.toString(), "juan", "nivel4")
        )

        val lista = findViewById<ListView>(R.id.opciones)
        lista.adapter = Adaptador(this, datos)


    }
}