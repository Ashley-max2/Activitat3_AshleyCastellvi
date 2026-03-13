package com.example.act3mobil_ashleycastellvi

import android.os.Bundle
import android.widget.HorizontalScrollView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

class Ejercicio11Activity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio11)

        val miScroll = findViewById<HorizontalScrollView>(R.id.mi_scroll_view)
        val btnToggle = findViewById<ToggleButton>(R.id.toggle_btn)

        btnToggle.setOnCheckedChangeListener { _, noHayLinea ->
            if (noHayLinea) {
                miScroll.isHorizontalScrollBarEnabled = false
            } else {
                miScroll.isHorizontalScrollBarEnabled = true
            }
        }

        findViewById<android.widget.Button>(R.id.btnBack).setOnClickListener { finish() }
    }
}
