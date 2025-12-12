package com.example.miapp.Componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.miapp.Modelos.Producto

@Composable
fun ListaDeProductos(
    productos: List<Producto>,
    agregar: (Producto) -> Unit,
    quitar: (Producto) -> Unit
) {
    Column {
        productos.forEach { prod ->
            ItemProducto(
                producto = prod,
                agregar = { agregar(prod) },
                quitar = { quitar(prod) }
            )
            Spacer(Modifier.height(10.dp))
        }
    }
}