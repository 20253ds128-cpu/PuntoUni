package mx.edu.utez.georeportes.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.edu.utez.georeportes.models.Punto
import mx.edu.utez.georeportes.ui.components.PuntoCard

// Pantalla principal: lista de puntos que vienen de la base de datos
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(
    puntos: List<Punto>,
    onIrACrear: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PuntoUni - Puntos en el Campus (${puntos.size})") }
            )
        },
        floatingActionButton = {
            // Boton para ir a la pantalla de crear punto
            FloatingActionButton(onClick = { onIrACrear() }) {
                Text("+")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            // Si todavia no hay puntos mostramos un mensaje
            if (puntos.isEmpty()) {
                Text(
                    "Aun no hay puntos, agrega uno con el boton +",
                    modifier = Modifier.padding(16.dp)
                )
            }

            // Lista de tarjetas, una por cada punto
            LazyColumn {
                items(puntos) {
                    PuntoCard(it)
                }
            }
        }
    }
}
