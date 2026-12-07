package mx.edu.utez.georeportes.network

import com.google.firebase.firestore.FirebaseFirestore
import mx.edu.utez.georeportes.models.Punto

class FirestoreService {
    // Referencia a la colección "puntos" en Cloud Firestore
    private val db = FirebaseFirestore.getInstance()
    private val coleccion = db.collection("puntos")

    // Guarda un punto nuevo en la nube
    fun guardarPunto(punto: Punto, onExito: () -> Unit, onError: (String) -> Unit) {
        val docRef = coleccion.document() // Genera ID automático
        val puntoConId = punto.copy(id = docRef.id)

        docRef.set(puntoConId)
            .addOnSuccessListener { onExito() }
            .addOnFailureListener { e -> onError(e.message ?: "Error al guardar") }
    }

    // Escucha cambios en tiempo real (si alguien agrega un punto, llega al instante)
    fun escucharPuntosEnTiempoReal(onDatosActualizados: (List<Punto>) -> Unit) {
        coleccion.addSnapshotListener { snapshot, error ->
            if (error != null || snapshot == null) return@addSnapshotListener

            val lista = snapshot.documents.mapNotNull { doc ->
                doc.toObject(Punto::class.java)
            }
            onDatosActualizados(lista)
        }
    }
}