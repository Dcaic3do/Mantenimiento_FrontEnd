package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Tarea (
    @SerializedName("id_tarea")
    val idTarea: Long? = null,
    val nombre: String
)