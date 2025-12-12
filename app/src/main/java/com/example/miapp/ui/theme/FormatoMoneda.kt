package com.example.miapp.ui.theme

import java.text.NumberFormat
import java.util.Locale

fun formatoCOP(valor: Int): String {
    val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
    formato.maximumFractionDigits = 0   // quita decimales
    return formato.format(valor)
}