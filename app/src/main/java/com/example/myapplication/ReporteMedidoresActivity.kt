package com.example.myapplication

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder

// Ventana aparte que muestra todos los medidores registrados
class ReporteMedidoresActivity : AppCompatActivity() {

    private lateinit var db: MedidorDbHelper
    private lateinit var lv: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private var registros: List<Medidor> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reporte_medidores)
        aplicarInsets(findViewById(R.id.main))

        db = MedidorDbHelper(this)
        lv = findViewById(R.id.lvReporteMedidores)

        adapter = ArrayAdapter(
            this,
            R.layout.item_medidor,
            R.id.tvItemMedidor,
            mutableListOf<String>()
        )
        lv.adapter = adapter

        // Al tocar un registro se abre una ventana emergente con su información
        lv.setOnItemClickListener { _, _, position, _ ->
            mostrarDetalle(registros[position])
        }

        findViewById<Button>(R.id.btnRegresarReporte).setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        cargarRegistros()
    }

    private fun cargarRegistros() {
        registros = db.listarTodos()
        adapter.clear()
        adapter.addAll(registros.map { "${it.codigo} - ${it.fecha}" })
        if (registros.isEmpty()) {
            Toast.makeText(this, "Aún no hay medidores registrados", Toast.LENGTH_SHORT).show()
        }
    }

    private fun mostrarDetalle(m: Medidor) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Medidor ${m.codigo}")
            .setMessage(
                "Fecha: ${m.fecha}\n" +
                    "Consumo: ${m.consumo}\n" +
                    "Barrio: ${m.barrio}\n" +
                    "Latitud: ${m.latitud}\n" +
                    "Longitud: ${m.longitud}"
            )
            .setPositiveButton("Cerrar", null)
            .show()
    }

    override fun onDestroy() {
        db.close()
        super.onDestroy()
    }
}
