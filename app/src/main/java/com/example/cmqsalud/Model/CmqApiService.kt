package com.example.cmqsalud.Model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// Data class que mapea los campos del JSON recibido desde la API
data class ComunicadoApi(
    val userId: Int = 1,
    val id: Int,
    val title: String,
    val body: String
)

// Interfaz ApiService con el metodo HTTP GET y el endpoint relativo
interface CmqApiService {
    @GET("posts/1")
    suspend fun obtenerComunicadoInstitucional(): ComunicadoApi
}

// Cliente Retrofit configurado con la Base URL y el convertidor Gson
object RetrofitClient {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val apiService: CmqApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CmqApiService::class.java)
    }
}