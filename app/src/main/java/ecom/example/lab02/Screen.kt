package ecom.example.lab02

sealed class Screen(val route: String) {
    object HabitList : Screen("habit_list")
    object HabitDetail : Screen("habit_detail/{habitId}") {
        fun createRoute(habitId: Int) = "habit_detail/$habitId"
    }
}