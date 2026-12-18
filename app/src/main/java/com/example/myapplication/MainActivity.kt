package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_MyApplication) // Cambia al tema normal al iniciar la app
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        aplicarInsets(findViewById(R.id.main))

        // Botón para ir a Home2
        findViewById<Button>(R.id.button).setOnClickListener {
            startActivity(Intent(this, Home2::class.java))
        }

        // Botón Clase 2 (GPS)
        findViewById<Button>(R.id.button3).setOnClickListener {
            startActivity(Intent(this, GpsActivity::class.java))
        }

        // Botón Clase 4 Taller (Medidor)
        findViewById<Button>(R.id.btnClase4).setOnClickListener {
            startActivity(Intent(this, MedidorActivity::class.java))
        }

        // Botonera del taller: cada botón abre un ejercicio
        val ejercicios = mapOf(
            R.id.btnEjercicio1 to Ejercicio1Activity::class.java,
            R.id.btnEjercicio2 to Ejercicio2Activity::class.java,
            R.id.btnEjercicio3 to Ejercicio3Activity::class.java,
            R.id.btnEjercicio4 to Ejercicio4Activity::class.java,
            R.id.btnEjercicio5 to Ejercicio5Activity::class.java
        )
        for ((idBoton, actividad) in ejercicios) {
            findViewById<Button>(idBoton).setOnClickListener {
                startActivity(Intent(this, actividad))
            }
        }
    }
}
