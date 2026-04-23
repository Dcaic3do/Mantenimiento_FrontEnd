package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class TecnicoTecnica (
    @SerializedName("id_tecnicoTecnica")
    val idTecnicoTecnica: Long? = null,
    @SerializedName("id_tecnico")
    val tecnico: Long,
    @SerializedName("id_tecnica")
    val tecnica: Long
)