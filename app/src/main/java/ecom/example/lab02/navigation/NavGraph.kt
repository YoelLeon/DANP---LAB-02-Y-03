package ecom.example.lab02.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

// IMPORTANTE: Reemplaza "ecom.example.lab02" con la ubicación real de tus archivos
import ecom.example.lab02.Screen
import ecom.example.lab02.viewmodel.HabitViewModel // Ajusta según tu carpeta
import ecom.example.lab02.screens.HabitListScreen
import ecom.example.lab02.screens.HabitDetailScreen

@Composable
fun SetupNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        // Forzamos que sea String para evitar la "ambigüedad de sobrecarga"
        startDestination = Screen.HabitList.route as String
    ) {
        // Pantalla 1: Lista de Hábitos
        composable(route = Screen.HabitList.route) {
            // Se especifica el tipo explícitamente para evitar errores de inferencia
            val viewModel: HabitViewModel = viewModel()

            HabitListScreen(
                viewModel = viewModel,
                onHabitClick = { habitId ->
                    navController.navigate(Screen.HabitDetail.createRoute(habitId))
                }
            )
        }

        // Pantalla 2: Detalle del Hábito
        composable(
            route = Screen.HabitDetail.route,
            arguments = listOf(navArgument("habitId") { type = NavType.IntType })
        ) { backStackEntry ->
            val habitId = backStackEntry.arguments?.getInt("habitId") ?: 0
            val viewModel: HabitViewModel = viewModel()

            HabitDetailScreen(
                habitId = habitId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}