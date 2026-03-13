package com.example.act3mobil_ashleycastellvi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Ejercicio12GridActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ej12_grid)
        findViewById<android.widget.Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}
