package com.example.mantenimientofrontend.Interfaces

import com.example.mantenimientofrontend.Model.TipoTurno
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface MantenimientoInterface {
    //Asignación
    @GET("/tipoTurno/listar")
    suspend fun listarTipoTurno(): List<TipoTurno>


}
object RetrofitClient {
    // private const val BASE_URL = "http://192.168.128.10:8080"
    private val BASE_URL = run {
        val fingerprint = android.os.Build.FINGERPRINT
        val model = android.os.Build.MODEL
        val manufacturer = android.os.Build.MANUFACTURER
        val brand = android.os.Build.BRAND
        val device = android.os.Build.DEVICE
        val product = android.os.Build.PRODUCT

        val isEmulator = (fingerprint.startsWith("generic")
                || fingerprint.lowercase().contains("vbox")
                || fingerprint.lowercase().contains("test-keys")
                || model.contains("Emulator")
                || model.contains("Android SDK built for x86")
                || manufacturer.contains("Genymotion")
                || (brand.startsWith("generic") && device.startsWith("generic"))
                || product == "google_sdk")

        if (isEmulator) {
            "http://10.0.2.2:8080/" // IP para emulador
        } else {
            "http://192.168.128.10:8080/" // IP para celular
        }
    }

    val apiService: MantenimientoInterface by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MantenimientoInterface::class.java)
    }
}