package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.TecnicoTecnica

class TecnicoTecnicaRepository {
    suspend fun listar(): List<TecnicoTecnica> {
        return RetrofitClient.apiService.listarTecnicoTecnica()
    }

    suspend fun obtenerPorID(id: Long): TecnicoTecnica {
        return RetrofitClient.apiService.obtenerTecnicoTecnicaPorID(id)
    }

    suspend fun guardar(tecnicoTecnica: TecnicoTecnica): TecnicoTecnica {
        return RetrofitClient.apiService.guardarTecnicoTecnica(tecnicoTecnica)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarTecnicoTecnica(id)
    }
}