package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Grupo (
    @SerializedName("id_grupo")
    val idGrupo: Long? = null,
    val nombre: String
)