package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalTime

data class Asignacion(
    val idAsignacion: Long?,
    val idSolicitud: Long?,
    val idTecnicoLider: Long?,
    val idTecnicoAcompanante: Long?,
    val horaInicioProgramada: String?,
    val horaFinProgramada: String?,
    val tiempoTrasladoMin: Float?,
    val estado: String?,
    val fechaProgramada: String?
)