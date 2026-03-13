package com.example.act3mobil_ashleycastellvi

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Ejercicio14Activity : AppCompatActivity() {

    var num1: Double = 0.0
    var num2: Double = 0.0
    var operacion: String = ""
    lateinit var pantalla: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ejercicio14)

        pantalla = findViewById(R.id.tvPantalla)

        val b0 = findViewById<Button>(R.id.btn0)
        val b1 = findViewById<Button>(R.id.btn1)
        val b2 = findViewById<Button>(R.id.btn2)
        val b3 = findViewById<Button>(R.id.btn3)
        val b4 = findViewById<Button>(R.id.btn4)
        val b5 = findViewById<Button>(R.id.btn5)
        val b6 = findViewById<Button>(R.id.btn6)
        val b7 = findViewById<Button>(R.id.btn7)
        val b8 = findViewById<Button>(R.id.btn8)
        val b9 = findViewById<Button>(R.id.btn9)

        val bSuma = findViewById<Button>(R.id.btnSuma)
        val bResta = findViewById<Button>(R.id.btnResta)
        val bMulti = findViewById<Button>(R.id.btnMulti)
        val bDiv = findViewById<Button>(R.id.btnDiv)
        val bIgual = findViewById<Button>(R.id.btnIgual)
        val bC = findViewById<Button>(R.id.btnC)

        b0.setOnClickListener { presionarNumero("0") }
        b1.setOnClickListener { presionarNumero("1") }
        b2.setOnClickListener { presionarNumero("2") }
        b3.setOnClickListener { presionarNumero("3") }
        b4.setOnClickListener { presionarNumero("4") }
        b5.setOnClickListener { presionarNumero("5") }
        b6.setOnClickListener { presionarNumero("6") }
        b7.setOnClickListener { presionarNumero("7") }
        b8.setOnClickListener { presionarNumero("8") }
        b9.setOnClickListener { presionarNumero("9") }

        bSuma.setOnClickListener {
            num1 = pantalla.text.toString().toDoubleOrNull() ?: 0.0
            operacion = "+"
            pantalla.text = ""
        }

        bResta.setOnClickListener {
            num1 = pantalla.text.toString().toDoubleOrNull() ?: 0.0
            operacion = "-"
            pantalla.text = ""
        }

        bMulti.setOnClickListener {
            num1 = pantalla.text.toString().toDoubleOrNull() ?: 0.0
            operacion = "*"
            pantalla.text = ""
        }

        bDiv.setOnClickListener {
            num1 = pantalla.text.toString().toDoubleOrNull() ?: 0.0
            operacion = "/"
            pantalla.text = ""
        }

        bC.setOnClickListener {
            pantalla.text = ""
            num1 = 0.0
            num2 = 0.0
            operacion = ""
        }

        bIgual.setOnClickListener {
            num2 = pantalla.text.toString().toDoubleOrNull() ?: 0.0
            var res = 0.0
            
            if (operacion == "+") {
                res = num1 + num2
            } else if (operacion == "-") {
                res = num1 - num2
            } else if (operacion == "*") {
                res = num1 * num2
            } else if (operacion == "/") {
                if (num2 != 0.0) {
                    res = num1 / num2
                } else {
                    pantalla.text = "Error"
                    return@setOnClickListener
                }
            }
            
            pantalla.text = res.toString()
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener { finish() }
    }

    fun presionarNumero(n: String) {
        if (pantalla.text.toString() == "0" || pantalla.text.toString() == "Error") {
            pantalla.text = n
        } else {
            pantalla.text = pantalla.text.toString() + n
        }
    }
}
