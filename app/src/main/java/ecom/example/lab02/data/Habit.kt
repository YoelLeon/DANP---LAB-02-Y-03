package ecom.example.lab02.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Marcamos esta clase como una Entidad de Room para persistencia
@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, // Identificador único necesario para navegación y Room

    val name: String, // Nombre del hábito

    val isCompletedToday: Boolean = false, // Punto 5: Para el cambio de color de la tarjeta

    val currentStreak: Int = 0, // Punto 3: Para el sistema de rachas (streaks)[cite: 2]

    val lastCompletionDate: Long = 0, // Punto 2: Base para el historial por días[cite: 2]

    val difficulty: String = "Normal" // Atributo extra para el estilo gamificado
)