package com.example.miapp.Views

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.miapp.Componentes.PresupuestoInput
import com.example.miapp.Modelos.Producto
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import com.example.miapp.Componentes.TotalPresupuesto
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.miapp.Componentes.*


@Composable
fun PresupuestoView() {
    var presupuesto by remember { mutableStateOf("") }

    var productos by remember {
        mutableStateOf(
            listOf(
                Producto(1, "Manzanas", 2000, "https://static.vecteezy.com/system/resources/previews/009/887/176/non_2x/red-apples-free-png.png" ),
                Producto(2, "Pan integral", 3500, "https://static.vecteezy.com/system/resources/previews/010/175/168/non_2x/sliced-whole-wheat-bread-cutout-file-png.png"),
                Producto(3, "Huevos x12", 12000,  "https://static.vecteezy.com/system/resources/previews/019/908/317/non_2x/fresh-chicken-eggs-in-woven-bamboo-basket-isolated-with-clipping-path-in-file-format-close-up-with-full-focus-png.png"),
                Producto(4, "Leche", 4500, "https://static.vecteezy.com/system/resources/thumbnails/048/094/360/small/a-milk-glass-with-splash-on-transparent-backdrop-free-png.png"),
                Producto(5, "Aguacate", 3000, "https://static.vecteezy.com/system/resources/previews/019/782/664/non_2x/avocado-cartoon-character-free-png.png")
            )
        )
    }

    val totalDinero = productos.sumOf { it.precio * it.cantidad }
    val totalProductos = productos.sumOf { it.cantidad }
    val presupuestoNum = presupuesto.toIntOrNull() ?: 0

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        PresupuestoInput(
            value = presupuesto,
            onValueChange = { presupuesto = it }
        )

        Spacer(modifier = Modifier.height(16.dp))


        TotalPresupuesto(
            totalDinero = totalDinero,
            totalProductos = totalProductos,
            presupuesto = presupuestoNum
        )

        ListaDeProductos(
            productos = productos,
            agregar = { p ->
                productos = productos.map {
                    if (it.id == p.id) it.copy(cantidad = it.cantidad + 1) else it
                }
            },
            quitar = { p ->
                productos = productos.map {
                    if (it.id == p.id && it.cantidad > 0)
                        it.copy(cantidad = it.cantidad - 1)
                    else it
                }
            }
        )


    }
}