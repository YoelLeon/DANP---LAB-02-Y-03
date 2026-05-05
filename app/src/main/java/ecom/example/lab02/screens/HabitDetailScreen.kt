package ecom.example.lab02.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
// IMPORTANTE: Asegúrate de que esta ruta sea la correcta para tu proyecto
import ecom.example.lab02.Screen
import ecom.example.lab02.viewmodel.HabitViewModel
import ecom.example.lab02.data.Habit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitDetailScreen(
    habitId: Int,
    viewModel: HabitViewModel,
    onBack: () -> Unit // Punto 10: Navegar hacia atrás
) {
    // Observamos la lista para obtener el nombre del hábito real según el ID
    val habits by viewModel.habits.collectAsState()
    val habit = habits.find { it.id == habitId }

    // Simulamos datos de historial para el mapa de contribuciones (Punto 2)
    val historyDays = remember { (1..28).map { it % 3 == 0 } }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(habit?.name ?: "Detalle del Hábito") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Historial de Consistencia",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // PUNTO 2: Mapa de contribuciones (Cuadritos)
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Últimos 28 días", fontSize = 14.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.height(8.dp))

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(7), // 7 días de la semana
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.height(160.dp)
                    ) {
                        items(historyDays.size) { index ->
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .background(
                                        color = if (historyDays[index]) Color(0xFF4CAF50) else Color(0xFFE0E0E0),
                                        shape = RoundedCornerShape(4.dp)
                                    )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Estadísticas adicionales (Punto 3: Rachas) usando datos reales si existen[cite: 2]
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                StatItem(label = "Racha Actual", value = "${habit?.currentStreak ?: 0} 🔥")
                StatItem(label = "Mejor Racha", value = "15 🏆")
            }
        }
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF6200EE))
        Text(text = label, fontSize = 12.sp, color = Color.Gray)
    }
}