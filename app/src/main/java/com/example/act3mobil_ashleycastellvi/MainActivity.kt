package com.example.act3mobil_ashleycastellvi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnEj11 = findViewById<Button>(R.id.btnEj11)
        val btnEj12 = findViewById<Button>(R.id.btnEj12)
        val btnEj13 = findViewById<Button>(R.id.btnEj13)
        val btnEj14 = findViewById<Button>(R.id.btnEj14)

        btnEj11.setOnClickListener {
            val intent = Intent(this, Ejercicio11Activity::class.java)
            startActivity(intent)
        }

        btnEj12.setOnClickListener {
            val i = Intent(this, Ejercicio12Activity::class.java)
            startActivity(i)
        }

        btnEj13.setOnClickListener {
            startActivity(Intent(this, Ejercicio13Activity::class.java))
        }

        btnEj14.setOnClickListener {
            startActivity(Intent(this, Ejercicio14Activity::class.java))
        }
    }
}
