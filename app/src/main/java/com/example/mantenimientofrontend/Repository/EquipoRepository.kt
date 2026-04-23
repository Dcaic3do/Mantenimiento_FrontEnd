package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Equipo

class EquipoRepository {
    suspend fun listar(): List<Equipo> {
        return RetrofitClient.apiService.listarequipos()
    }

    suspend fun obtenerPorID(id: Long): Equipo {
        return RetrofitClient.apiService.obtenerEquipoPorID(id)
    }

    suspend fun guardar(equipo: Equipo): Equipo {
        return RetrofitClient.apiService.guardarEquipo(equipo)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarEquipo(id)
    }
}