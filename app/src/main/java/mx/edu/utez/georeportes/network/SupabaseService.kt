package mx.edu.utez.georeportes.network

import mx.edu.utez.georeportes.BuildConfig
import mx.edu.utez.georeportes.models.Punto
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

// 1. Interfaz con los endpoints REST generados por Supabase (como vimos en clase)
interface SupabaseApi {
    @GET("rest/v1/puntos")
    suspend fun obtenerPuntos(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("select") select: String = "*",
        @Query("order") order: String = "id.desc"
    ): List<Punto>

    @POST("rest/v1/puntos")
    suspend fun crearPunto(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Body punto: Punto
    )

    @DELETE("rest/v1/puntos")
    suspend fun borrarPunto(
        @Header("apikey") apiKey: String,
        @Header("Authorization") auth: String,
        @Query("id") idFiltro: String,
    )
}

// 2. Cliente Retrofit listo para usar desde el ViewModel
object SupabaseService {
    private const val BASE_URL = BuildConfig.SUPABASE_URL
    private const val API_KEY = BuildConfig.SUPABASE_KEY

    private val api: SupabaseApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SupabaseApi::class.java)
    }

    suspend fun traerPuntos(): List<Punto> {
        return api.obtenerPuntos(
            apiKey = API_KEY,
            auth = "Bearer $API_KEY"
        )
    }

    suspend fun guardarPunto(punto: Punto) {
        api.crearPunto(
            apiKey = API_KEY,
            auth = "Bearer $API_KEY",
            punto = punto
        )
    }

    suspend fun eliminarPunto(id: Long) {
        api.borrarPunto(
            apiKey = API_KEY,
            auth = "Bearer $API_KEY",
            idFiltro = "eq.$id"
        )
    }
}