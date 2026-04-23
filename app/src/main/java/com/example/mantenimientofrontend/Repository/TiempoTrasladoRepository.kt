package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.TiempoTraslado

class TiempoTrasladoRepository {
    suspend fun listar(): List<TiempoTraslado> {
        return RetrofitClient.apiService.listarTiempoTraslado()
    }

    suspend fun obtenerPorID(id: Long): TiempoTraslado {
        return RetrofitClient.apiService.obtenerTiempoTrasladoPorID(id)
    }

    suspend fun guardar(tiempoTraslado: TiempoTraslado): TiempoTraslado {
        return RetrofitClient.apiService.guardarTiempoTraslado(tiempoTraslado)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarTiempoTraslado(id)
    }
}