package com.example.miapp.Modelos

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Int,
    val imagen: String,
    var cantidad: Int = 0
)
