package mx.edu.utez.georeportes.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import mx.edu.utez.georeportes.models.Punto

// Tarjeta que muestra un punto de la lista (igual que PhotoCard en Retrofit4E)
@Composable
fun PuntoCard(
    punto: Punto,
    esMio: Boolean,
    onEliminarClick: () -> Unit
) {

    // El contexto lo necesitamos para abrir Google Maps
    val contexto = LocalContext.current

    Card(
        modifier = Modifier.padding(10.dp, 5.dp)
            .fillMaxWidth()) {

        Column(modifier = Modifier.padding(10.dp)) {
            Text(punto.nombre)
            Text("Categoria: ${punto.categoria}")
            Text(punto.descripcion)
            Text("Lat: ${punto.latitud}  Lon: ${punto.longitud}")

            Row {
                // Boton que abre Google Maps en las coordenadas del punto
                Button(onClick = {
                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("geo:${punto.latitud},${punto.longitud}?q=${punto.latitud},${punto.longitud}(${punto.nombre})")
                    )
                    contexto.startActivity(intent)
                }) {
                    Text("Como llegar")
                }

                if (esMio) {
                    IconButton(onClick = onEliminarClick) {
                       Icon(
                           imageVector = Icons.Default.Delete,
                           contentDescription = "Eliminar"
                       )
                    }
                }
            }
        }
    }
}
