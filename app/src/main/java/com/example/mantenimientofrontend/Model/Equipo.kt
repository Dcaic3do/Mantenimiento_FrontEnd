package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Equipo (
    @SerializedName("id_equipo")
    val idEquipo: Long? = null,
    @SerializedName("id_flota")
    val flota: Long,
    val nombre: String
)
