package com.example.act3mobil_ashleycastellvi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Ejercicio12TableActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ej12_table)
        findViewById<android.widget.Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}
