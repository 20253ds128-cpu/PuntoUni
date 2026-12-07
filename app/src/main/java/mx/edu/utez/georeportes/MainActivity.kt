package mx.edu.utez.georeportes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import mx.edu.utez.georeportes.ui.screens.CrearScreen
import mx.edu.utez.georeportes.ui.screens.ListaScreen
import mx.edu.utez.georeportes.ui.viewmodel.PuntoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Puedes dejar MaterialTheme o GeoReportesTheme (el que te haya creado Android Studio)
            MaterialTheme {
                val navController = rememberNavController()
                val viewModel: PuntoViewModel = viewModel()
                val puntos by viewModel.puntos.collectAsState()

                NavHost(navController = navController, startDestination = "lista") {
                    composable("lista") {
                        ListaScreen(
                            puntos = puntos,
                            onIrACrear = { navController.navigate("crear") }
                        )
                    }
                    composable("crear") {
                        CrearScreen(
                            onGuardarPunto = { nombre, desc, cat, lat, lon ->
                                viewModel.agregarPunto(nombre, desc, cat, lat, lon) {
                                    navController.popBackStack()
                                }
                            },
                            onVolver = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}