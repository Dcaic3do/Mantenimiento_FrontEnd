package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Grupo

class GrupoRepository {
    suspend fun listar(): List<Grupo> {
        return RetrofitClient.apiService.listarGrupos()
    }

    suspend fun obtenerPorID(id: Long): Grupo {
        return RetrofitClient.apiService.obtenerGrupoPorID(id)
    }

    suspend fun guardar(grupo: Grupo): Grupo {
        return RetrofitClient.apiService.guardarGrupo(grupo)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarGrupo(id)
    }
}