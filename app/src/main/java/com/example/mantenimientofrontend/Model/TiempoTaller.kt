package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class TiempoTaller (
    @SerializedName("id_tiempoTaller")
    val idTiempoTaller: Long? = null,
    @SerializedName("id_zona")
    val zona: Long,
    val minutosDesdeTaller: Long
)