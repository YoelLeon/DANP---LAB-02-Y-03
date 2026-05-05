package ecom.example.lab02.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import ecom.example.lab02.data.Habit
import ecom.example.lab02.data.HabitDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HabitViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = HabitDatabase.getDatabase(application).habitDao()

    // Estado para la lista de hábitos (Punto 4: Filtros)
    private val _habits = MutableStateFlow<List<Habit>>(emptyList())
    val habits: StateFlow<List<Habit>> = _habits

    init {
        // Al iniciar, cargamos todos los hábitos (Persistencia)
        viewModelScope.launch {
            dao.getAllHabits().collectLatest {
                _habits.value = it
            }
        }
    }

    // Punto 5: Lógica para marcar como completado y cambiar color
    fun toggleHabitCompletion(habit: Habit) {
        viewModelScope.launch {
            val isNowCompleted = !habit.isCompletedToday

            // Punto 3: Lógica básica de Rachas (Streaks)[cite: 2]
            val newStreak = if (isNowCompleted) habit.currentStreak + 1 else habit.currentStreak

            val updatedHabit = habit.copy(
                isCompletedToday = isNowCompleted,
                currentStreak = newStreak,
                lastCompletionDate = if (isNowCompleted) System.currentTimeMillis() else habit.lastCompletionDate
            )
            dao.updateHabit(updatedHabit)
        }
    }

    // Función para insertar nuevos hábitos para probar la app
    fun addHabit(name: String) {
        viewModelScope.launch {
            dao.insertHabit(Habit(name = name))
        }
    }
}