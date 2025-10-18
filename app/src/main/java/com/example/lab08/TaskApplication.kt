// En un nuevo archivo: TaskApplication.kt
package com.example.lab08

import android.app.Application // Asegúrate de tener este import

class TaskApplication : Application() {
    // Usamos 'lazy' para que la base de datos se cree solo cuando se necesite por primera vez.
    val database: TaskDatabase by lazy { TaskDatabase.getDatabase(this) }
}
