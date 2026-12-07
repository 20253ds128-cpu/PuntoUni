package mx.edu.utez.georeportes.network

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationListener
import android.location.LocationManager
import androidx.core.content.ContextCompat

// Servicio para obtener la ubicacion del GPS (igual que en GPSMapas4E)
class LocationService(private val contexto: Context) {

    // LocationManager es el servicio de Android que maneja el GPS
    private val locationManager = contexto.getSystemService(Context.LOCATION_SERVICE)
            as LocationManager

    // Revisa si el usuario ya dio el permiso de ubicacion
    // checkSelfPermission -> PERMISSION_GRANTED | PERMISSION_DENIED
    fun tienePermiso(): Boolean {
        return ContextCompat.checkSelfPermission(
            contexto,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    // Empieza a escuchar el GPS: cada vez que cambia la ubicacion
    // se ejecuta el locationListener que recibimos de la pantalla
    fun iniciarUbicacion(locationListener: LocationListener) {
        if (ContextCompat.checkSelfPermission(
                contexto,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            locationManager.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                1000, // cada 1 segundo
                1f,   // o cada 1 metro
                locationListener
            )
        }
    }

    // Deja de escuchar el GPS para no gastar bateria
    fun detenerUbicacion(locationListener: LocationListener) {
        locationManager.removeUpdates(locationListener)
    }
}
