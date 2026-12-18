package com.example.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class Medidor(
    val id: Long,
    val codigo: String,
    val consumo: Double,
    val barrio: String,
    val latitud: Double,
    val longitud: Double,
    val fecha: String
)

// Base de datos SQLite para los medidores de la Clase 4
class MedidorDbHelper(context: Context) : SQLiteOpenHelper(context, "medidores.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE medidores (
                _id INTEGER PRIMARY KEY AUTOINCREMENT,
                codigo TEXT NOT NULL,
                consumo REAL NOT NULL,
                barrio TEXT NOT NULL,
                latitud REAL NOT NULL,
                longitud REAL NOT NULL,
                fecha TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS medidores")
        onCreate(db)
    }

    // Devuelve el id de la fila insertada, o -1 si falló
    fun insertar(m: Medidor): Long {
        val valores = ContentValues().apply {
            put("codigo", m.codigo)
            put("consumo", m.consumo)
            put("barrio", m.barrio)
            put("latitud", m.latitud)
            put("longitud", m.longitud)
            put("fecha", m.fecha)
        }
        return writableDatabase.insert("medidores", null, valores)
    }

    // Lista todos los registros, del más reciente al más antiguo
    fun listarTodos(): List<Medidor> {
        val lista = mutableListOf<Medidor>()
        readableDatabase.query("medidores", null, null, null, null, null, "_id DESC").use { c ->
            val iId = c.getColumnIndexOrThrow("_id")
            val iCodigo = c.getColumnIndexOrThrow("codigo")
            val iConsumo = c.getColumnIndexOrThrow("consumo")
            val iBarrio = c.getColumnIndexOrThrow("barrio")
            val iLatitud = c.getColumnIndexOrThrow("latitud")
            val iLongitud = c.getColumnIndexOrThrow("longitud")
            val iFecha = c.getColumnIndexOrThrow("fecha")
            while (c.moveToNext()) {
                lista.add(
                    Medidor(
                        id = c.getLong(iId),
                        codigo = c.getString(iCodigo),
                        consumo = c.getDouble(iConsumo),
                        barrio = c.getString(iBarrio),
                        latitud = c.getDouble(iLatitud),
                        longitud = c.getDouble(iLongitud),
                        fecha = c.getString(iFecha)
                    )
                )
            }
        }
        return lista
    }
}
