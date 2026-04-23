package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Tecnico

class TecnicoRepository {
    suspend fun listar(): List<Tecnico> {
        return RetrofitClient.apiService.listarTecnicos()
    }

    suspend fun obtenerPorID(id: Long): Tecnico {
        return RetrofitClient.apiService.obtenerTecnicoPorID(id)
    }

    suspend fun guardar(tecnico: Tecnico): Tecnico {
        return RetrofitClient.apiService.guardarTecnico(tecnico)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarTecnico(id)
    }
}