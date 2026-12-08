package mx.edu.utez.georeportes.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mx.edu.utez.georeportes.models.Punto
import mx.edu.utez.georeportes.network.SupabaseService

class PuntoViewModel : ViewModel() {

    private val _puntos = MutableStateFlow<List<Punto>>(emptyList())
    val puntos: StateFlow<List<Punto>> = _puntos.asStateFlow()

    init {
        cargarPuntos()
    }

    fun cargarPuntos() {
        viewModelScope.launch {
            try {
                _puntos.value = SupabaseService.traerPuntos()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun agregarPunto(
        nombre: String,
        descripcion: String,
        categoria: String,
        latitud: Double,
        longitud: Double,
        dispositivoId: String,
        onTerminado: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                val nuevoPunto = Punto(
                    nombre = nombre,
                    descripcion = descripcion,
                    categoria = categoria,
                    latitud = latitud,
                    longitud = longitud,
                    dispositivoId = dispositivoId
                )
                SupabaseService.guardarPunto(nuevoPunto)
                cargarPuntos() // Refresca la lista con el nuevo registro SQL
                onTerminado()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun eliminarPunto(id: Long) {
        viewModelScope.launch {
            try {
                SupabaseService.eliminarPunto(id)
                cargarPuntos() // Refresca la lista tras borrar en SQL
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}