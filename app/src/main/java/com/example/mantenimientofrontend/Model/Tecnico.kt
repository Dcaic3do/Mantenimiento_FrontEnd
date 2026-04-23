package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Tecnico (
    @SerializedName("id_tecnico")
    val idTecnico: Long? = null,
    val nombre: String,
    @SerializedName("id_grupo")
    val grupo: Long,
    val activo: Boolean
)