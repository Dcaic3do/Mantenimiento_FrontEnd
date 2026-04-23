package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.SolicitudInspeccion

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
}