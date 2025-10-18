package com.example.lab08
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.lab08.TaskDao

class TaskViewModel(private val dao: TaskDao) : ViewModel() {


    // Estado para la lista de tareas
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks



    init {
        // Este bloque es crucial
        viewModelScope.launch {
            // CORRECIÓN: Usa "dao" en lugar de "taskDao"
            dao.getAllTasks().collect { taskList ->
                _tasks.value = taskList
            }
        }
    }



    // Función para añadir una nueva tarea
    fun addTask(description: String) {
        val newTask = Task(description = description)
        viewModelScope.launch {
            dao.insertTask(newTask)

        }
    }


    fun editTask(task: Task, newDescription: String) { // <-- AÑADE ESTA FUNCIÓN
        viewModelScope.launch {
            val updatedTask = task.copy(description = newDescription)
            dao.updateTask(updatedTask)
        }
    }

    fun deleteTask(task: Task) { // <-- AÑADE ESTA FUNCIÓN
        viewModelScope.launch {
            dao.deleteTask(task)
        }
    }
    // Función para alternar el estado de completado de una tarea
    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            val updatedTask = task.copy(isCompleted = !task.isCompleted)
            dao.updateTask(updatedTask)

        }
    }


    // Función para eliminar todas las tareas
    fun deleteAllTasks() {
        viewModelScope.launch {
            dao.deleteAllTasks()
            _tasks.value = emptyList() // Vaciamos la lista en el estado
        }
    }
    // Al final de TaskViewModel.kt
    class TaskViewModelFactory(private val taskDao: TaskDao) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return TaskViewModel(taskDao) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }

}

