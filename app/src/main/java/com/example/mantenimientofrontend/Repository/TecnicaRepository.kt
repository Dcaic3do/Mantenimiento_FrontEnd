package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Tecnica

class TecnicaRepository {
    suspend fun listar(): List<Tecnica> {
        return RetrofitClient.apiService.listarTecnicas()
    }

    suspend fun obtenerPorID(id: Long): Tecnica {
        return RetrofitClient.apiService.obtenerTecnicaPorID(id)
    }

    suspend fun guardar(tecnica: Tecnica): Tecnica {
        return RetrofitClient.apiService.guardarTecnica(tecnica)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarTecnica(id)
    }
}