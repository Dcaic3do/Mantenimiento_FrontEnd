package com.example.mantenimientofrontend.Interfaces

import com.example.mantenimientofrontend.Model.TipoTurno
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface MantenimientoInterface {

    @GET("tipoTurno/listar")
    suspend fun listar(): List<TipoTurno>
}

object RetrofitClient {

    // 🔥 FORZADO PARA EMULADOR (esto soluciona tu error actual)
    private const val BASE_URL = "http://10.0.2.2:8080/"

    val apiService: MantenimientoInterface by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MantenimientoInterface::class.java)
    }
}