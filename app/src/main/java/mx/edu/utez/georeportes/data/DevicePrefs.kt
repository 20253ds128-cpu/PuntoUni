package mx.edu.utez.georeportes.data

import android.content.Context
import java.util.UUID

class DevicePrefs(context: Context) {
    private val prefs = context.getSharedPreferences("puntouni_prefs", Context.MODE_PRIVATE)

    fun obtenerDispositivoId(): String {
        var id = prefs.getString("dispositivo_id", null)
        if (id == null) {
            id = UUID.randomUUID().toString()
            prefs.edit().putString("dispositivo_id", id).apply()
        }
        return id
    }
}