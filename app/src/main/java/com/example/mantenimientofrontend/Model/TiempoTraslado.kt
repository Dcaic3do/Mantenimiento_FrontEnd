package com.example.mantenimientofrontend.Model

import com.google.gson.annotations.SerializedName

data class TiempoTraslado (
    @SerializedName("id_tiempoTraslado")
    val idTiempoTraslado: Long? = null,
    @SerializedName("idZonaOrigen")
    val zonaOrigen: Long,
    @SerializedName("idZonaDestino")
    val zonaDestino: Long,
    val minutos: Long
)