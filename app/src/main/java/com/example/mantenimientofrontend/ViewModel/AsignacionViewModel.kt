package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.Asignacion
import com.example.mantenimientofrontend.Model.SolicitudInspeccion
import com.example.mantenimientofrontend.Model.Tecnico
import com.example.mantenimientofrontend.Repository.AsignacionRepository
import com.example.mantenimientofrontend.Repository.SolicitudInspeccionRepository
import com.example.mantenimientofrontend.Repository.TecnicoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AsignacionViewModel : ViewModel() {

    private val asignacionRepository = AsignacionRepository()
    private val tecnicoRepository = TecnicoRepository()
    private val solicitudInspeccionRepository = SolicitudInspeccionRepository()

    private val _solicitudes = MutableStateFlow<List<SolicitudInspeccion>>(emptyList())
    val solicitudes = _solicitudes

    private val _tecnicos = MutableStateFlow<List<Tecnico>>(emptyList())
    val tecnicos = _tecnicos

    private val _asignaciones = MutableLiveData<List<Asignacion>>(emptyList())
    val asignaciones: MutableLiveData<List<Asignacion>> = _asignaciones

    fun cargarDatos() {
        viewModelScope.launch {
            try {
                val sol = solicitudInspeccionRepository.listar()
                val tec = tecnicoRepository.listar()
                val asig = asignacionRepository.listar()

                _solicitudes.value = sol
                _tecnicos.value = tec
                _asignaciones.value = asig

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun listar() {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    asignacionRepository.listar()
                }
                _asignaciones.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _asignaciones.postValue(emptyList())
                e.printStackTrace()
            }
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    asignacionRepository.obtenerPorID(id)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(asignacion: Asignacion) {
        viewModelScope.launch {
            try {
                asignacionRepository.guardar(asignacion)
                listar()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun eliminar(id: Long) {
        viewModelScope.launch {
            try {
                asignacionRepository.eliminar(id)
                listar()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun ejecutarAsignacion() {
        viewModelScope.launch {
            try {
                val resultado = asignacionRepository.ejecutarAsignacion()
                listar()
                // opcional: logs o UI state
                println("Asignaciones generadas: $resultado")
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}