package ecom.example.lab02.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {

    // Punto 1 y 4: Obtiene todos los hábitos.
    // Usamos Flow para que la UI se recomponga automáticamente al cambiar datos.
    @Query("SELECT * FROM habits")
    fun getAllHabits(): Flow<List<Habit>>

    // Punto 4: Filtro para hábitos completados o pendientes.
    @Query("SELECT * FROM habits WHERE isCompletedToday = :isCompleted")
    fun getHabitsByStatus(isCompleted: Boolean): Flow<List<Habit>>

    // Para la navegación del Lab 03: Obtener un solo hábito por su ID.
    @Query("SELECT * FROM habits WHERE id = :habitId")
    suspend fun getHabitById(habitId: Int): Habit?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: Habit)

    // Punto 5: Al actualizar, cambiaremos el estado isCompletedToday para el color[cite: 2].
    @Update
    suspend fun updateHabit(habit: Habit)

    @Delete
    suspend fun deleteHabit(habit: Habit)
}