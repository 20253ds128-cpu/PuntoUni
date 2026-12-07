package mx.edu.utez.georeportes.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.edu.utez.georeportes.models.Punto

@Composable
fun ListaScreen(
    puntos: List<Punto>,
    onIrACrear: () -> Unit
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onIrACrear) {
                Text("+")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text("Puntos en el Campus (${puntos.size})", style = MaterialTheme.typography.headlineSmall)
            // TODO (Rama de tu compañero): Reemplazar esto por un LazyColumn con PuntoCard
            puntos.forEach { punto ->
                Text("- ${punto.nombre} (${punto.categoria}): ${punto.descripcion}")
            }
        }
    }
}