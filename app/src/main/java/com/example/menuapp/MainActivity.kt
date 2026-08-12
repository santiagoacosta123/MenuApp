package com.example.tuapp

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnInicio = findViewById<LinearLayout>(R.id.btnInicio)
        val btnMenu = findViewById<LinearLayout>(R.id.btnMenu)
        val btnAsistencia = findViewById<LinearLayout>(R.id.btnAsistencia)
        val btnPreparacion = findViewById<LinearLayout>(R.id.btnPreparacion)
        val btnMas = findViewById<LinearLayout>(R.id.btnMas)

        btnInicio.setOnClickListener {
            Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()
        }

        btnMenu.setOnClickListener {
            Toast.makeText(this, "Menú", Toast.LENGTH_SHORT).show()
        }

        btnAsistencia.setOnClickListener {
            Toast.makeText(this, "Asistencia", Toast.LENGTH_SHORT).show()
        }

        btnPreparacion.setOnClickListener {
            Toast.makeText(this, "Preparación", Toast.LENGTH_SHORT).show()
        }

        btnMas.setOnClickListener {
            Toast.makeText(this, "Más", Toast.LENGTH_SHORT).show()
        }
    }
}