package com.example.act3mobil_ashleycastellvi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Ejercicio12Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio12)

        val btnTable = findViewById<Button>(R.id.btnTable)
        val btnGrid = findViewById<Button>(R.id.btnGrid)
        val btnLinear = findViewById<Button>(R.id.btnLinear)

        btnTable.setOnClickListener {
            startActivity(Intent(this, Ejercicio12TableActivity::class.java))
        }

        btnGrid.setOnClickListener {
            startActivity(Intent(this, Ejercicio12GridActivity::class.java))
        }

        btnLinear.setOnClickListener {
            startActivity(Intent(this, Ejercicio12LinearActivity::class.java))
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}
