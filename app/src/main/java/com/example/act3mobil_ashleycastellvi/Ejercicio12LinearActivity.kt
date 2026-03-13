package com.example.act3mobil_ashleycastellvi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Ejercicio12LinearActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ej12_linear)
        findViewById<android.widget.Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}
