package com.example.miapp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.miapp.ui.theme.MiAppTheme
import com.example.miapp.Views.PresupuestoView


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiAppTheme {
                // A surface container using the 'background' color from the theme
                PresupuestoView()
                }
        }
    }
}



