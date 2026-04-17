package com.example.mantenimientofrontend

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.TipoTurno

class TipoTurnoRepository {
    suspend fun listarTipoTurno(): List<TipoTurno>{
        return RetrofitClient.apiService.listarTipoTurno()
    }
}