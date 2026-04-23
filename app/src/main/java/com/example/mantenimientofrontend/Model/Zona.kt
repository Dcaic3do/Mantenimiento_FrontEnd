package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Zona (
    @SerializedName("id_zona")
    val idZona: Long? = null,
    val nombre: String
)