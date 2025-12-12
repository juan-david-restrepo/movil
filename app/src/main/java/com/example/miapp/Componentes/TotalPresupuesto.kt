package com.example.miapp.Componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun TotalPresupuesto(totalDinero: Int, totalProductos: Int, presupuesto: Int){

    val color = if (totalDinero > presupuesto) Color.Red else Color.Green

    Row (
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Text(
            text = "Total gastado: $totalDinero",
            color = color,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            text = "Productos: $totalProductos",
            style = MaterialTheme.typography.titleMedium
        )
    }
}