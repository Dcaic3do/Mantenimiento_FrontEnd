package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Equipo (
    val idEquipo: Long? = null,
    val idFlota: Long,
    val nombre: String
)
