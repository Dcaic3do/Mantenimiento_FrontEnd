package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.TipoTurno

class TipoTurnoRepository {
    suspend fun listar(): List<TipoTurno>{
        return RetrofitClient.apiService.listarTipoTurno()
    }
    suspend fun obtenerPorID(id: Long): TipoTurno {
        return RetrofitClient.apiService.obtenerTipoTurnoPorID(id)
    }

    suspend fun guardar(tipoTurno: TipoTurno): TipoTurno {
        return RetrofitClient.apiService.guardarTipoTurno(tipoTurno)
    }

    suspend fun eliminar(idTipoTurno: Long) {
        RetrofitClient.apiService.eliminarTipoTurno(idTipoTurno)
    }
}