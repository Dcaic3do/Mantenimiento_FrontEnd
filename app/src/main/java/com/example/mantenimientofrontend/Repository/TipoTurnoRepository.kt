package com.example.mantenimientofrontend.Repository

import com.example.mantenimientofrontend.Interfaces.RetrofitClient
import com.example.mantenimientofrontend.Model.TipoTurno

class TipoTurnoRepository {
    suspend fun listar(): List<TipoTurno>{
        return RetrofitClient.apiService.listar()
    }
}