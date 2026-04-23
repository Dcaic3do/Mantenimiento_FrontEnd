package com.example.mantenimientofrontend.Interfaces

import com.example.mantenimientofrontend.Model.Asignacion
import com.example.mantenimientofrontend.Model.Equipo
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
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface MantenimientoInterface {
    // Asignacion
    @GET("asignacion/listar")
    suspend fun listarAsignaciones(): List<Asignacion>

    @GET("/asignacion/listar/{idAsignacion}")
    suspend fun obtenerAsignacionPorID(@Path("idAsignacion") id: Long): Asignacion

    @POST("/asignacion/guardar")
    suspend fun guardarAsignacion(@Body asignacion: Asignacion): Asignacion

    @DELETE("/asignacion/eliminar/{idAsignacion}")
    suspend fun eliminarAsignacion(@Path("idAsignacion") id: Long): Response<Void>

    // Equipo
    @GET("equipo/listar")
    suspend fun listarequipos(): List<Equipo>

    @GET("/equipo/listar/{idEquipo}")
    suspend fun obtenerEquipoPorID(@Path("idEquipo") id: Long): Equipo

    @POST("/equipo/guardar")
    suspend fun guardarEquipo(@Body equipo: Equipo): Equipo

    @DELETE("/equipo/eliminar/{idEquipo}")
    suspend fun eliminarEquipo(@Path("idEquipo") id: Long): Response<Void>

    // Flota
    @GET("flota/listar")
    suspend fun listarFlotas(): List<Flota>

    @GET("flota/listar/{idFlota}")
    suspend fun obtenerFlotaPorID(@Path("idFlota") id: Long): Flota

    @POST("flota/guardar")
    suspend fun guardarFlota(@Body flota: Flota): Flota

    @DELETE("flota/eliminar/{idFlota}")
    suspend fun eliminarFlota(@Path("idFlota") id: Long): Response<Void>


    // Grupo
    @GET("grupo/listar")
    suspend fun listarGrupos(): List<Grupo>

    @GET("grupo/listar/{idGrupo}")
    suspend fun obtenerGrupoPorID(@Path("idGrupo") id: Long): Grupo

    @POST("grupo/guardar")
    suspend fun guardarGrupo(@Body grupo: Grupo): Grupo

    @DELETE("grupo/eliminar/{idGrupo}")
    suspend fun eliminarGrupo(@Path("idGrupo") id: Long): Response<Void>


    // SolicitudInspeccion
    @GET("solicitudInspeccion/listar")
    suspend fun listarSolicitudes(): List<SolicitudInspeccion>

    @GET("solicitudInspeccion/listar/{idSolicitudInspeccion}")
    suspend fun obtenerSolicitudPorID(@Path("idSolicitudInspeccion") id: Long): SolicitudInspeccion

    @POST("solicitudInspeccion/guardar")
    suspend fun guardarSolicitud(@Body solicitud: SolicitudInspeccion): SolicitudInspeccion

    @DELETE("solicitudInspeccion/eliminar/{idSolicitudInspeccion}")
    suspend fun eliminarSolicitud(@Path("idSolicitudInspeccion") id: Long): Response<Void>


    // Tarea
    @GET("tarea/listar")
    suspend fun listarTareas(): List<Tarea>

    @GET("tarea/listar/{idTarea}")
    suspend fun obtenerTareaPorID(@Path("idTarea") id: Long): Tarea

    @POST("tarea/guardar")
    suspend fun guardarTarea(@Body tarea: Tarea): Tarea

    @DELETE("tarea/eliminar/{idTarea}")
    suspend fun eliminarTarea(@Path("idTarea") id: Long): Response<Void>


    // Tecnica
    @GET("tecnica/listar")
    suspend fun listarTecnicas(): List<Tecnica>

    @GET("tecnica/listar/{idTecnica}")
    suspend fun obtenerTecnicaPorID(@Path("idTecnica") id: Long): Tecnica

    @POST("tecnica/guardar")
    suspend fun guardarTecnica(@Body tecnica: Tecnica): Tecnica

    @DELETE("tecnica/eliminar/{idTecnica}")
    suspend fun eliminarTecnica(@Path("idTecnica") id: Long): Response<Void>


    // Tecnico
    @GET("tecnico/listar")
    suspend fun listarTecnicos(): List<Tecnico>

    @GET("tecnico/listar/{idTecnico}")
    suspend fun obtenerTecnicoPorID(@Path("idTecnico") id: Long): Tecnico

    @POST("tecnico/guardar")
    suspend fun guardarTecnico(@Body tecnico: Tecnico): Tecnico

    @DELETE("tecnico/eliminar/{idTecnico}")
    suspend fun eliminarTecnico(@Path("idTecnico") id: Long): Response<Void>


    // TecnicoTecnica
    @GET("tecnicoTecnica/listar")
    suspend fun listarTecnicoTecnica(): List<TecnicoTecnica>

    @GET("tecnicoTecnica/listar/{idTecnicoTecnica}")
    suspend fun obtenerTecnicoTecnicaPorID(@Path("idTecnicoTecnica") id: Long): TecnicoTecnica

    @POST("tecnicoTecnica/guardar")
    suspend fun guardarTecnicoTecnica(@Body tecnicoTecnica: TecnicoTecnica): TecnicoTecnica

    @DELETE("tecnicoTecnica/eliminar/{idTecnicoTecnica}")
    suspend fun eliminarTecnicoTecnica(@Path("idTecnicoTecnica") id: Long): Response<Void>


    // TiempoTaller
    @GET("tiempoTaller/listar")
    suspend fun listarTiempoTaller(): List<TiempoTaller>

    @GET("tiempoTaller/listar/{idTiempoTaller}")
    suspend fun obtenerTiempoTallerPorID(@Path("idTiempoTaller") id: Long): TiempoTaller

    @POST("tiempoTaller/guardar")
    suspend fun guardarTiempoTaller(@Body tiempoTaller: TiempoTaller): TiempoTaller

    @DELETE("tiempoTaller/eliminar/{idTiempoTaller}")
    suspend fun eliminarTiempoTaller(@Path("idTiempoTallerd") id: Long): Response<Void>


    // TiempoTraslado
    @GET("tiempoTraslado/listar")
    suspend fun listarTiempoTraslado(): List<TiempoTraslado>

    @GET("tiempoTraslado/listar/{idTiempoTraslado}")
    suspend fun obtenerTiempoTrasladoPorID(@Path("idTiempoTraslado") id: Long): TiempoTraslado

    @POST("tiempoTraslado/guardar")
    suspend fun guardarTiempoTraslado(@Body tiempoTraslado: TiempoTraslado): TiempoTraslado

    @DELETE("tiempoTraslado/eliminar/{idTiempoTraslado}")
    suspend fun eliminarTiempoTraslado(@Path("idTiempoTraslado") id: Long): Response<Void>

    // Tipo Turno
    @GET("tipoTurno/listar")
    suspend fun listarTipoTurno(): List<TipoTurno>

    @GET("tipoTurno/listar/{idTipoTurno}")
    suspend fun obtenerTipoTurnoPorID(@Path("idTipoTurno") id: Long): TipoTurno

    @POST("tipoTurno/guardar")
    suspend fun guardarTipoTurno(@Body tipoTurno: TipoTurno): TipoTurno

    @DELETE("tipoTurno/eliminar/{idTipoTurno}")
    suspend fun eliminarTipoTurno(@Path("idTipoTurno") id: Long): Response<Void>

    // Turno
    @GET("turno/listar")
    suspend fun listarTurnos(): List<Turno>

    @GET("turno/listar/{idTurno}")
    suspend fun obtenerTurnoPorID(@Path("idTurno") id: Long): Turno

    @POST("turno/guardar")
    suspend fun guardarTurno(@Body turno: Turno): Turno

    @DELETE("turno/eliminar/{idTurno}")
    suspend fun eliminarTurno(@Path("idTurno") id: Long): Response<Void>


    // Zona
    @GET("zona/listar")
    suspend fun listarZonas(): List<Zona>

    @GET("zona/listar/{idZona}")
    suspend fun obtenerZonaPorID(@Path("idZona") id: Long): Zona

    @POST("zona/guardar")
    suspend fun guardarZona(@Body zona: Zona): Zona

    @DELETE("zona/eliminar/{idZona}")
    suspend fun eliminarZona(@Path("idZona") id: Long): Response<Void>
}

object RetrofitClient {

    // 🔥 FORZADO PARA EMULADOR (esto soluciona tu error actual)
    private const val BASE_URL = "http://10.0.2.2:8080/"

    val apiService: MantenimientoInterface by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MantenimientoInterface::class.java)
    }
}