package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class Tecnico (
    val idTecnico: Long?,
    val nombre: String,
    val idGrupo: Long,
    val activo: Boolean
)