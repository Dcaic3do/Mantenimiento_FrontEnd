package com.example.mantenimientofrontend.Model

import android.R
import com.google.gson.annotations.SerializedName
import java.time.LocalTime

data class TipoTurno(
    @SerializedName("id_tipoTurno")
    val idTipoTurno: Long? = null,
    val tipo: String,
    val horaInicio: String,
    val horaFin: String
)

