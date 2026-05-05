package ecom.example.lab02.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ecom.example.lab02.data.Habit
import ecom.example.lab02.viewmodel.HabitViewModel
import androidx.lifecycle.viewmodel.compose.viewModel // Para el método viewModel()
import androidx.compose.runtime.collectAsState      // Para el .collectAsState()
import androidx.compose.runtime.getValue
import ecom.example.lab02.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HabitListScreen(
    viewModel: HabitViewModel,
    onHabitClick: (Int) -> Unit
) {
    // Usamos collectAsState() para observar los cambios en la lista de hábitos
    val habits by viewModel.habits.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var newHabitName by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Mis Desafíos", fontWeight = FontWeight.Bold) })
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = Color(0xFF6200EE)
            ) {
                // CORRECCIÓN: Se eliminó el texto "强化" y se asignó correctamente tint = Color.White
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Añadir",
                    tint = Color.White
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(habits) { habit ->
                    HabitCard(
                        habit = habit,
                        onToggle = { viewModel.toggleHabitCompletion(habit) },
                        onClick = { onHabitClick(habit.id) }
                    )
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Nuevo Hábito") },
            text = {
                TextField(
                    value = newHabitName,
                    onValueChange = { newHabitName = it },
                    placeholder = { Text("Ej. Beber agua") }
                )
            },
            confirmButton = {
                // Punto 1: Persistencia - Añadir hábito a través del ViewModel[cite: 2]
                TextButton(onClick = {
                    if (newHabitName.isNotBlank()) {
                        viewModel.addHabit(newHabitName)
                        newHabitName = ""
                        showDialog = false
                    }
                }) { Text("Añadir") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
fun HabitCard(habit: Habit, onToggle: () -> Unit, onClick: () -> Unit) {
    // PUNTO 5: Cambio de color dinámico según el estado[cite: 2]
    val cardColor = if (habit.isCompletedToday) Color(0xFFC8E6C9) else Color.White
    val accentColor = if (habit.isCompletedToday) Color(0xFF388E3C) else Color(0xFF6200EE)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (habit.isCompletedToday) Icons.Default.CheckCircle else Icons.Default.Star,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(habit.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                // PUNTO 3: Visualización de Rachas[cite: 2]
                Text("Racha: ${habit.currentStreak} 🔥", fontSize = 14.sp, color = Color.Gray)
            }
            Checkbox(
                checked = habit.isCompletedToday,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(checkedColor = accentColor)
            )
        }
    }
}