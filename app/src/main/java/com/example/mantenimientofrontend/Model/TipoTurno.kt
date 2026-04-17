package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName
import java.time.LocalTime

data class TipoTurno(
    @SerializedName("id_tipoTurno")
    val idTipoTurno: Long? = null,
    val tipo: String,
    val horaInicio: LocalTime,
    val horaFin: LocalTime
)

