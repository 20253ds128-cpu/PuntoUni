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
            // 1. Si el telefono ya tiene una ubicacion guardada, la usamos de inmediato
            val ultimaUbicacion =
                locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                    ?: locationManager.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
            if (ultimaUbicacion != null) {
                locationListener.onLocationChanged(ultimaUbicacion)
            }

            // 2. GPS: es el mas preciso, pero bajo techo puede tardar mucho o no funcionar
            locationManager.requestLocationUpdates(
                LocationManager.GPS_PROVIDER,
                1000, // cada 1 segundo
                1f,   // o cada 1 metro
                locationListener
            )

            // 3. Red (Wi-Fi y antenas): menos preciso, pero funciona dentro de edificios
            if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
                locationManager.requestLocationUpdates(
                    LocationManager.NETWORK_PROVIDER,
                    1000,
                    1f,
                    locationListener
                )
            }
        }
    }

    // Deja de escuchar el GPS para no gastar bateria
    fun detenerUbicacion(locationListener: LocationListener) {
        locationManager.removeUpdates(locationListener)
    }
}
