package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Asignacion (
    @SerializedName("id_asignacion")
    val idAsignacion: Long? = null,
    @SerializedName("id_solicitud")
    val solicitud: Long,
    @SerializedName("id_tecnico_lider")
    val tecnicoLider: Long,
    @SerializedName("id_tecnico_acompanante")
    val tecnicoAcompanante: Long,
    @SerializedName("id_turno")
    val turno: Long,
    val horaInicioProgramada: String,
    val horaFinProgramada: String,
    val tiempoTrasladoMin: Float,
    val estado: String
)