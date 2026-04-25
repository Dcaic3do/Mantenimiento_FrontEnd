package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Asignacion

class AsignacionRepository {
    suspend fun listar(): List<Asignacion> {
        return RetrofitClient.apiService.listarAsignaciones()
    }

    suspend fun obtenerPorID(id: Long): Asignacion {
        return RetrofitClient.apiService.obtenerAsignacionPorID(id)
    }

    suspend fun guardar(asignacion: Asignacion): Asignacion {
        return RetrofitClient.apiService.guardarAsignacion(asignacion)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarAsignacion(id)
    }

    suspend fun ejecutarAsignacion(): List<Asignacion> {
        return RetrofitClient.apiService.ejecutarAsignacion()
    }
}