package mx.edu.utez.georeportes.ui.viewmodel

import androidx.lifecycle.ViewModel
import mx.edu.utez.georeportes.models.Punto
import mx.edu.utez.georeportes.network.FirestoreService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PuntoViewModel : ViewModel() {
    private val firestoreService = FirestoreService()

    private val _puntos = MutableStateFlow<List<Punto>>(emptyList())
    val puntos: StateFlow<List<Punto>> = _puntos.asStateFlow()

    init {
        // Al iniciar el ViewModel, nos conectamos a escuchar Firebase en vivo
        firestoreService.escucharPuntosEnTiempoReal { listaNueva ->
            _puntos.value = listaNueva
        }
    }

    fun agregarPunto(
        nombre: String,
        descripcion: String,
        categoria: String,
        latitud: Double,
        longitud: Double,
        onTerminado: () -> Unit
    ) {
        val nuevoPunto = Punto(
            nombre = nombre,
            descripcion = descripcion,
            categoria = categoria,
            latitud = latitud,
            longitud = longitud
        )
        firestoreService.guardarPunto(
            punto = nuevoPunto,
            onExito = { onTerminado() },
            onError = { /* Puedes loguear el error si gustas */ }
        )
    }
}