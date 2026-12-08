package mx.edu.utez.georeportes.ui.screens

import android.Manifest
import android.location.Location
import android.location.LocationListener
import android.os.Bundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import mx.edu.utez.georeportes.network.LocationService

// Pantalla con el formulario para registrar un punto nuevo
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearScreen(
    onGuardarPunto: (String, String, String, Double, Double) -> Unit,
    onVolver: () -> Unit
) {
    val contexto = LocalContext.current
    val locationService = remember { LocationService(contexto) }

    // Estados de los campos del formulario
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }

    // Estados del GPS
    var latitud by remember { mutableStateOf(0.0) }
    var longitud by remember { mutableStateOf(0.0) }
    var ubicacionObtenida by remember { mutableStateOf(false) }

    var errorMessage by remember { mutableStateOf("") }

    // Categorias que puede elegir el usuario
    val categorias = listOf("Wi-Fi", "Enchufes", "Mesas de estudio", "Comida economica")

    // Cada vez que el GPS detecta una ubicacion se actualizan los estados.
    // Se escriben las 4 funciones porque en Android 10 o anterior son obligatorias:
    // con la forma corta LocationListener { ... } la app se cierra al prender/apagar el GPS
    val locationListener = remember {
        object : LocationListener {
            override fun onLocationChanged(location: Location) {
                latitud = location.latitude
                longitud = location.longitude
                ubicacionObtenida = true
            }

            // Se llama cuando el usuario prende el GPS
            override fun onProviderEnabled(provider: String) {}

            // Se llama cuando el usuario apaga el GPS
            override fun onProviderDisabled(provider: String) {}

            // Solo existe en Android 10 o anterior
            @Deprecated("Deprecated in Java")
            override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
        }
    }

    // Contrato para pedir los permisos de ubicacion (igual que en GPSMapas4E)
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) {
        if (it[Manifest.permission.ACCESS_FINE_LOCATION] == true) {
            locationService.iniciarUbicacion(locationListener)
        } else {
            errorMessage = "Se necesita el permiso de ubicacion"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Nuevo Punto") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del lugar") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripcion") },
                modifier = Modifier.fillMaxWidth()
            )

            // Seleccion de categoria con un boton por cada opcion
            Text("Categoria: $categoria", modifier = Modifier.padding(top = 8.dp))
            for (i in 0 until categorias.size) {
                Button(
                    onClick = { categoria = categorias[i] },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(categorias[i])
                }
            }

            // Boton del GPS: si no hay permiso lo pedimos, si hay empezamos a escuchar
            Button(
                onClick = {
                    if (locationService.tienePermiso()) {
                        locationService.iniciarUbicacion(locationListener)
                    } else {
                        permissionLauncher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
            ) {
                Text("Obtener mi ubicacion")
            }

            if (ubicacionObtenida) {
                Text("Latitud: $latitud")
                Text("Longitud: $longitud")
            } else {
                Text("Ubicacion pendiente")
            }

            Row(modifier = Modifier.padding(top = 8.dp)) {
                Button(onClick = {
                    locationService.detenerUbicacion(locationListener)
                    onVolver()
                }, modifier = Modifier.padding(end = 8.dp)) {
                    Text("Volver")
                }

                Button(onClick = {
                    // Validamos que el formulario este completo antes de guardar
                    if (nombre == "" || categoria == "") {
                        errorMessage = "Escribe el nombre y elige una categoria"
                    } else if (!ubicacionObtenida) {
                        errorMessage = "Primero obten tu ubicacion"
                    } else {
                        errorMessage = ""
                        locationService.detenerUbicacion(locationListener)
                        onGuardarPunto(nombre, descripcion, categoria, latitud, longitud)
                    }
                }) {
                    Text("Guardar")
                }
            }

            Text(errorMessage)
        }
    }
}
