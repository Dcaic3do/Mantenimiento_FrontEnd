package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Flota

class FlotaRepository {

    suspend fun listar(): List<Flota> {
        return RetrofitClient.apiService.listarFlotas()
    }

    suspend fun obtenerPorID(id: Long): Flota {
        return RetrofitClient.apiService.obtenerFlotaPorID(id)
    }

    suspend fun guardar(flota: Flota): Flota {
        return RetrofitClient.apiService.guardarFlota(flota)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarFlota(id)
    }
}