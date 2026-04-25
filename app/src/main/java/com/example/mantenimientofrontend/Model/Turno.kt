package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName
import java.util.Date

data class Turno (
    @SerializedName("id_turno")
    val idTurno: Long? = null,
    @SerializedName("id_grupo")
    val grupo: Long,
    val fecha: Date,
    @SerializedName("id_tipo_turno")
    val tipoTurno: Long
)