package com.example.mantenimientofrontend.Interfaces

import com.example.mantenimientofrontend.Model.Asignacion
import com.example.mantenimientofrontend.Model.Equipo
import com.example.mantenimientofrontend.Model.EstadoRequest
import com.example.mantenimientofrontend.Model.Flota
import com.example.mantenimientofrontend.Model.Grupo
import com.example.mantenimientofrontend.Model.SolicitudInspeccion
import com.example.mantenimientofrontend.Model.Tarea
import com.example.mantenimientofrontend.Model.Tecnica
import com.example.mantenimientofrontend.Model.Tecnico
import com.example.mantenimientofrontend.Model.TecnicoTecnica
import com.example.mantenimientofrontend.Model.TiempoTaller
import com.example.mantenimientofrontend.Model.TiempoTraslado
import com.example.mantenimientofrontend.Model.TipoTurno
import com.example.mantenimientofrontend.Model.Turno
import com.example.mantenimientofrontend.Model.Zona
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import java.util.concurrent.TimeUnit

interface MantenimientoInterface {
    // Asignacion
    @GET("asignacion/listar")
    suspend fun listarAsignaciones(): List<Asignacion>

    @GET("asignacion/listar/{id_asignacion}")
    suspend fun obtenerAsignacionPorID(@Path("id_asignacion") id: Long): Asignacion

    @POST("asignacion/guardar")
    suspend fun guardarAsignacion(@Body asignacion: Asignacion): Asignacion

    @DELETE("asignacion/eliminar/{id_asignacion}")
    suspend fun eliminarAsignacion(@Path("id_asignacion") id: Long): Response<Void>

    // Equipo
    @GET("equipo/listar")
    suspend fun listarequipos(): List<Equipo>

    @GET("equipo/listar/{id_equipo}")
    suspend fun obtenerEquipoPorID(@Path("id_equipo") id: Long): Equipo

    @POST("equipo/guardar")
    suspend fun guardarEquipo(@Body equipo: Equipo): Equipo

    @DELETE("equipo/eliminar/{id_equipo}")
    suspend fun eliminarEquipo(@Path("id_equipo") id: Long): Response<Void>

    // Flota
    @GET("flota/listar")
    suspend fun listarFlotas(): List<Flota>

    @GET("flota/listar/{id_flota}")
    suspend fun obtenerFlotaPorID(@Path("id_flota") id: Long): Flota

    @POST("flota/guardar")
    suspend fun guardarFlota(@Body flota: Flota): Flota

    @DELETE("flota/eliminar/{id_flota}")
    suspend fun eliminarFlota(@Path("id_flota") id: Long): Response<Void>


    // Grupo
    @GET("grupo/listar")
    suspend fun listarGrupos(): List<Grupo>

    @GET("grupo/listar/{id_grupo}")
    suspend fun obtenerGrupoPorID(@Path("id_grupo") id: Long): Grupo

    @POST("grupo/guardar")
    suspend fun guardarGrupo(@Body grupo: Grupo): Grupo

    @DELETE("grupo/eliminar/{id_grupo}")
    suspend fun eliminarGrupo(@Path("id_grupo") id: Long): Response<Void>


    // SolicitudInspeccion
    @GET("solicitudInspeccion/listar")
    suspend fun listarSolicitudes(): List<SolicitudInspeccion>

    @GET("solicitudInspeccion/listar/{id_solicitudInspeccion}")
    suspend fun obtenerSolicitudPorID(@Path("id_solicitudInspeccion") id: Long): SolicitudInspeccion

    @POST("solicitudInspeccion/guardar")
    suspend fun guardarSolicitud(@Body solicitud: SolicitudInspeccion): SolicitudInspeccion

    @DELETE("solicitudInspeccion/eliminar/{id_solicitudInspeccion}")
    suspend fun eliminarSolicitud(@Path("id_solicitudInspeccion") id: Long): Response<Void>

    @PUT("solicitudInspeccion/actualizar/{id_solicitudInspeccion}")
    suspend fun actualizarEstado(
        @Path("id_solicitudInspeccion") id: Long,
        @Body request: EstadoRequest
    ): Response<Void>

    // Tarea
    @GET("tarea/listar")
    suspend fun listarTareas(): List<Tarea>

    @GET("tarea/listar/{id_tarea}")
    suspend fun obtenerTareaPorID(@Path("id_tarea") id: Long): Tarea

    @POST("tarea/guardar")
    suspend fun guardarTarea(@Body tarea: Tarea): Tarea

    @DELETE("tarea/eliminar/{id_tarea}")
    suspend fun eliminarTarea(@Path("id_tarea") id: Long): Response<Void>


    // Tecnica
    @GET("tecnica/listar")
    suspend fun listarTecnicas(): List<Tecnica>

    @GET("tecnica/listar/{id_tecnica}")
    suspend fun obtenerTecnicaPorID(@Path("id_tecnica") id: Long): Tecnica

    @POST("tecnica/guardar")
    suspend fun guardarTecnica(@Body tecnica: Tecnica): Tecnica

    @DELETE("tecnica/eliminar/{id_tecnica}")
    suspend fun eliminarTecnica(@Path("id_tecnica") id: Long): Response<Void>


    // Tecnico
    @GET("tecnico/listar")
    suspend fun listarTecnicos(): List<Tecnico>

    @GET("tecnico/listar/{id_tecnico}")
    suspend fun obtenerTecnicoPorID(@Path("id_tecnico") id: Long): Tecnico

    @POST("tecnico/guardar")
    suspend fun guardarTecnico(@Body tecnico: Tecnico): Tecnico

    @DELETE("tecnico/eliminar/{id_tecnico}")
    suspend fun eliminarTecnico(@Path("id_tecnico") id: Long): Response<Void>


    // TecnicoTecnica
    @GET("tecnicoTecnica/listar")
    suspend fun listarTecnicoTecnica(): List<TecnicoTecnica>

    @GET("tecnicoTecnica/listar/{id_tecnicoTecnica}")
    suspend fun obtenerTecnicoTecnicaPorID(@Path("id_tecnicoTecnica") id: Long): TecnicoTecnica

    @POST("tecnicoTecnica/guardar")
    suspend fun guardarTecnicoTecnica(@Body tecnicoTecnica: TecnicoTecnica): TecnicoTecnica

    @DELETE("tecnicoTecnica/eliminar/{id_tecnicoTecnica}")
    suspend fun eliminarTecnicoTecnica(@Path("id_tecnicoTecnica") id: Long): Response<Void>


    // TiempoTaller
    @GET("tiempoTaller/listar")
    suspend fun listarTiempoTaller(): List<TiempoTaller>

    @GET("tiempoTaller/listar/{id_tiempoTaller}")
    suspend fun obtenerTiempoTallerPorID(@Path("id_tiempoTaller") id: Long): TiempoTaller

    @POST("tiempoTaller/guardar")
    suspend fun guardarTiempoTaller(@Body tiempoTaller: TiempoTaller): TiempoTaller

    @DELETE("tiempoTaller/eliminar/{id_tiempoTaller}")
    suspend fun eliminarTiempoTaller(@Path("id_tiempoTaller") id: Long): Response<Void>


    // TiempoTraslado
    @GET("tiempoTraslado/listar")
    suspend fun listarTiempoTraslado(): List<TiempoTraslado>

    @GET("tiempoTraslado/listar/{id_tiempoTraslado}")
    suspend fun obtenerTiempoTrasladoPorID(@Path("id_tiempoTraslado") id: Long): TiempoTraslado

    @POST("tiempoTraslado/guardar")
    suspend fun guardarTiempoTraslado(@Body tiempoTraslado: TiempoTraslado): TiempoTraslado

    @DELETE("tiempoTraslado/eliminar/{id_tiempoTraslado}")
    suspend fun eliminarTiempoTraslado(@Path("id_tiempoTraslado") id: Long): Response<Void>

    // Tipo Turno
    @GET("tipoTurno/listar")
    suspend fun listarTipoTurno(): List<TipoTurno>

    @GET("tipoTurno/listar/{id_tipoTurno}")
    suspend fun obtenerTipoTurnoPorID(@Path("id_tipoTurno") id: Long): TipoTurno

    @POST("tipoTurno/guardar")
    suspend fun guardarTipoTurno(@Body tipoTurno: TipoTurno): TipoTurno

    @DELETE("tipoTurno/eliminar/{id_tipoTurno}")
    suspend fun eliminarTipoTurno(@Path("id_tipoTurno") id: Long): Response<Void>

    // Turno
    @GET("turno/listar")
    suspend fun listarTurnos(): List<Turno>

    @GET("turno/listar/{id_turno}")
    suspend fun obtenerTurnoPorID(@Path("id_turno") id: Long): Turno

    @POST("turno/guardar")
    suspend fun guardarTurno(@Body turno: Turno): Turno

    @DELETE("turno/eliminar/{id_turno}")
    suspend fun eliminarTurno(@Path("id_turno") id: Long): Response<Void>


    // Zona
    @GET("zona/listar")
    suspend fun listarZonas(): List<Zona>

    @GET("zona/listar/{id_zona}")
    suspend fun obtenerZonaPorID(@Path("id_zona") id: Long): Zona

    @POST("zona/guardar")
    suspend fun guardarZona(@Body zona: Zona): Zona

    @DELETE("zona/eliminar/{id_zona}")
    suspend fun eliminarZona(@Path("id_zona") id: Long): Response<Void>

    // Asignacion Automatica
    @POST("asignaciones/asignar_automaticamente")
    suspend fun ejecutarAsignacion(): List<Asignacion>
}

object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2:8080/"

    val apiService: MantenimientoInterface by lazy {

        val client = OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.MINUTES)
            .readTimeout(60, TimeUnit.MINUTES)
            .writeTimeout(60, TimeUnit.MINUTES)
            .build()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MantenimientoInterface::class.java)
    }
}