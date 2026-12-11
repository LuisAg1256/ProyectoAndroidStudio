package com.example.myapplication

import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Suma el espacio de las barras del sistema al padding que ya tenga la vista
fun AppCompatActivity.aplicarInsets(vista: View) {
    val l = vista.paddingLeft
    val t = vista.paddingTop
    val r = vista.paddingRight
    val b = vista.paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(vista) { v, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(l + bars.left, t + bars.top, r + bars.right, b + bars.bottom)
        insets
    }
}
