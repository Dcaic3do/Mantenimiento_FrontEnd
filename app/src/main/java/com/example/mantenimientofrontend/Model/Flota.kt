package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Flota (
    @SerializedName("id_flota")
    val idFlota: Long? = null,
    val nombre: String
)