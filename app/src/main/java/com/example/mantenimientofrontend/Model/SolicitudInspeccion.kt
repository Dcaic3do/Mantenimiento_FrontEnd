package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName
import kotlinx.datetime.LocalDateTime
import java.sql.Date

data class SolicitudInspeccion (
    val idSolicitudInspeccion: Long? = null,
    val ot: String,
    val idEquipo: Long,
    val idFlota: Long,
    val idTarea: Long,
    val idTecnica: Long,
    val idZona: Long,
    val duracionEstimadaHrs: Float,
    val fechaSolicitada: String,
    val estado: String
)