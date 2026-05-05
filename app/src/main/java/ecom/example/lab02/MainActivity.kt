package ecom.example.lab02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import ecom.example.lab02.navigation.SetupNavGraph
import ecom.example.lab02.ui.theme.Lab02Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab02Theme {
                // Creamos el NavController que gestionará el Back Stack
                val navController = rememberNavController()

                // Llamamos a nuestro grafo de navegación configurado en el Paso 6
                SetupNavGraph(navController = navController)
            }
        }
    }
}