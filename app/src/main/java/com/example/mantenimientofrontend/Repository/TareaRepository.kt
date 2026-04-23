package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.Tarea

class TareaRepository {
    suspend fun listar(): List<Tarea> {
        return RetrofitClient.apiService.listarTareas()
    }

    suspend fun obtenerPorID(id: Long): Tarea {
        return RetrofitClient.apiService.obtenerTareaPorID(id)
    }

    suspend fun guardar(tarea: Tarea): Tarea {
        return RetrofitClient.apiService.guardarTarea(tarea)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarTarea(id)
    }
}