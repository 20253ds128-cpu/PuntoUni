package mx.edu.utez.georeportes.models

data class Punto(
    val id: Long? = null,
    val nombre: String = "",
    val descripcion: String = "",
    val categoria: String = "",
    val latitud: Double = 0.0,
    val longitud: Double = 0.0
)