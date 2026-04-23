package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Zona

class ZonaRepository {
    suspend fun listar(): List<Zona> {
        return RetrofitClient.apiService.listarZonas()
    }

    suspend fun obtenerPorID(id: Long): Zona {
        return RetrofitClient.apiService.obtenerZonaPorID(id)
    }

    suspend fun guardar(zona: Zona): Zona {
        return RetrofitClient.apiService.guardarZona(zona)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarZona(id)
    }
}