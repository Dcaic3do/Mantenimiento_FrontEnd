package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.EstadoRequest
import com.example.mantenimientofrontend.Model.SolicitudInspeccion
import retrofit2.Response


class SolicitudInspeccionRepository {

    suspend fun listar(): List<SolicitudInspeccion> {
        return RetrofitClient.apiService.listarSolicitudes()
    }

    suspend fun obtenerPorID(id: Long): SolicitudInspeccion {
        return RetrofitClient.apiService.obtenerSolicitudPorID(id)
    }

    suspend fun guardar(solicitud: SolicitudInspeccion): SolicitudInspeccion {
        return RetrofitClient.apiService.guardarSolicitud(solicitud)
    }

    suspend fun eliminar(id: Long) {
        RetrofitClient.apiService.eliminarSolicitud(id)
    }

    suspend fun actualizarEstado(id: Long, request: EstadoRequest): Response<Void> {
        return RetrofitClient.apiService.actualizarEstado(id, request)
    }
}