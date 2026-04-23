package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Tecnica (
    @SerializedName("id_tecnica")
    val idTecnica: Long? = null,
    val nombre: String,
    val descripcion: String
)