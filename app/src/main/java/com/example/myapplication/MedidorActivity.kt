package com.example.myapplication

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MedidorActivity : AppCompatActivity() {

    private lateinit var db: MedidorDbHelper
    private lateinit var etCodigo: EditText
    private lateinit var etConsumo: EditText
    private lateinit var etBarrio: EditText
    private lateinit var etLatitud: EditText
    private lateinit var etLongitud: EditText
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    // Mismo flujo de permisos que GpsActivity
    private val locationPermissionRequest = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        when {
            permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false) ||
                permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false) -> {
                obtenerUbicacion()
            }
            else -> mensaje("Permiso de ubicación denegado")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_medidor)
        aplicarInsets(findViewById(R.id.main))

        db = MedidorDbHelper(this)
        etCodigo = findViewById(R.id.etCodigoMedidor)
        etConsumo = findViewById(R.id.etConsumoMedidor)
        etBarrio = findViewById(R.id.etBarrioMedidor)
        etLatitud = findViewById(R.id.etLatitudMedidor)
        etLongitud = findViewById(R.id.etLongitudMedidor)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        findViewById<Button>(R.id.btnObtenerUbicacion).setOnClickListener {
            verificarYObtenerUbicacion()
        }

        findViewById<Button>(R.id.btnGuardarMedidor).setOnClickListener { guardar() }

        findViewById<Button>(R.id.btnVerReporte).setOnClickListener {
            startActivity(Intent(this, ReporteMedidoresActivity::class.java))
        }
    }

    private fun verificarYObtenerUbicacion() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> obtenerUbicacion()
            else -> locationPermissionRequest.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    // Llena latitud y longitud con la última ubicación conocida del dispositivo
    @SuppressLint("MissingPermission")
    private fun obtenerUbicacion() {
        try {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                if (location != null) {
                    etLatitud.setText(String.format(Locale.US, "%.6f", location.latitude))
                    etLongitud.setText(String.format(Locale.US, "%.6f", location.longitude))
                    mensaje("Ubicación obtenida")
                } else {
                    mensaje("No se pudo obtener la ubicación actual")
                }
            }
        } catch (e: SecurityException) {
            mensaje("Error de permisos: ${e.message}")
        }
    }

    private fun guardar() {
        val codigo = etCodigo.text.toString().trim()
        if (codigo.isEmpty()) {
            mensaje("Ingresa el código del medidor")
            return
        }

        // Acepta coma o punto como separador decimal
        val consumo = etConsumo.text.toString().trim().replace(',', '.').toDoubleOrNull()
        if (consumo == null) {
            mensaje("Ingresa un número de consumo válido")
            return
        }

        val barrio = etBarrio.text.toString().trim()
        if (barrio.isEmpty()) {
            mensaje("Ingresa el barrio")
            return
        }

        val latitud = etLatitud.text.toString().trim().replace(',', '.').toDoubleOrNull()
        if (latitud == null) {
            mensaje("Obtén la ubicación o ingresa una latitud válida")
            return
        }

        val longitud = etLongitud.text.toString().trim().replace(',', '.').toDoubleOrNull()
        if (longitud == null) {
            mensaje("Obtén la ubicación o ingresa una longitud válida")
            return
        }

        val fecha = SimpleDateFormat("dd/MM/yy", Locale.getDefault()).format(Date())
        val id = db.insertar(Medidor(0, codigo, consumo, barrio, latitud, longitud, fecha))

        if (id == -1L) {
            mensaje("No se pudo guardar el medidor")
        } else {
            mensaje("Medidor guardado")
            limpiarFormulario()
        }
    }

    private fun limpiarFormulario() {
        etCodigo.text?.clear()
        etConsumo.text?.clear()
        etBarrio.text?.clear()
        etLatitud.text?.clear()
        etLongitud.text?.clear()
        etCodigo.requestFocus()
    }

    private fun mensaje(texto: String) {
        Toast.makeText(this, texto, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        db.close()
        super.onDestroy()
    }
}
