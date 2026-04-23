package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName
import java.sql.Date

data class SolicitudInspeccion (
    @SerializedName("id_solicitudInspeccion")
    val idSolicitudInspeccion: Long? = null,
    val ot: String,
    @SerializedName("id_equipo")
    val equipo: Long,
    @SerializedName("id_flota")
    val flota: Long,
    @SerializedName("id_tarea")
    val tarea: Long,
    @SerializedName("id_tecnica")
    val tecnica: Long,
    @SerializedName("id_zona")
    val zona: Long,
    val duracionEstimadaHrs: Float,
    val fechaSolicitada: Date,
    val estado: String
)