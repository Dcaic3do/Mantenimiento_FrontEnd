package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class TipoTurno(
    @SerializedName("id_tipoTurno")
    val idTipoTurno: Long? = null,
    val tipo: String,
    val horaInicio: String,
    val horaFin: String
)

