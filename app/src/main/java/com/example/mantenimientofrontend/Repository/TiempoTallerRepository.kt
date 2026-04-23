package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.TiempoTaller

class TiempoTallerRepository {
    suspend fun listar(): List<TiempoTaller> {
        return RetrofitClient.apiService.listarTiempoTaller()
    }

    suspend fun obtenerPorID(id: Long): TiempoTaller {
        return RetrofitClient.apiService.obtenerTiempoTallerPorID(id)
    }

    suspend fun guardar(tiempoTaller: TiempoTaller): TiempoTaller {
        return RetrofitClient.apiService.guardarTiempoTaller(tiempoTaller)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarTiempoTaller(id)
    }
}