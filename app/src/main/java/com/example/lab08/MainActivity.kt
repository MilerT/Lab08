// En MainActivity.kt
package com.example.lab08

import androidx.compose.foundation.layout.fillMaxSize // Importa esto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.lab08.ui.theme.Lab08Theme
import com.example.lab08.TaskViewModel.TaskViewModelFactory


// Asegúrate de que TaskViewModelFactory esté importada.
// Si está en el mismo paquete, no es necesario, pero si está en otro, sí.
// import com.example.lab08.TaskViewModelFactory

class MainActivity : ComponentActivity() {

    // Usa la factoría para obtener el ViewModel
    private val viewModel: TaskViewModel by viewModels {
        // CORRECCIÓN: Llama a la factoría directamente.
        TaskViewModelFactory((application as TaskApplication).database.taskDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab08Theme {
                // ↓↓↓ ENVUELVE TU PANTALLA EN UN SURFACE ↓↓↓
                Surface(
                    modifier = Modifier.fillMaxSize(), // Ocupa toda la pantalla
                    // Usa el color de fondo del tema
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    TaskScreen(viewModel)
                }
            }
        }
    }
}
