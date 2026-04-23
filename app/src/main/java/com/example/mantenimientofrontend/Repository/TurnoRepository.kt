package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Turno

class TurnoRepository {
    suspend fun listar(): List<Turno> {
        return RetrofitClient.apiService.listarTurnos()
    }

    suspend fun obtenerPorID(id: Long): Turno {
        return RetrofitClient.apiService.obtenerTurnoPorID(id)
    }

    suspend fun guardar(turno: Turno): Turno {
        return RetrofitClient.apiService.guardarTurno(turno)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarTurno(id)
    }
}