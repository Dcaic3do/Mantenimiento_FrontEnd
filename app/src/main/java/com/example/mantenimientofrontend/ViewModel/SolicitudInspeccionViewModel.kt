package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.EstadoRequest
import com.example.mantenimientofrontend.Model.SolicitudInspeccion
import com.example.mantenimientofrontend.Repository.SolicitudInspeccionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Response

class SolicitudInspeccionViewModel : ViewModel() {
    private val repository = SolicitudInspeccionRepository()

    private val _solicitudes = MutableLiveData<List<SolicitudInspeccion>>(emptyList())
    val solicitudes: LiveData<List<SolicitudInspeccion>> = _solicitudes

    private val _solicitud = MutableLiveData<SolicitudInspeccion>()
    val solicitud: LiveData<SolicitudInspeccion> = _solicitud

    fun listar() {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _solicitudes.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _solicitudes.postValue(emptyList())
                // Aquí podrías manejar el error, e.g., mostrar un mensaje al usuario
                e.printStackTrace()
            }
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.obtenerPorID(id)
                }
                _solicitud.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(solicitudInspeccion: SolicitudInspeccion) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    repository.guardar(solicitudInspeccion)
                }
                listar()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun eliminar(id: Long) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    repository.eliminar(id)
                }
                listar()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    suspend fun actualizarEstado(id: Long, request: EstadoRequest): Response<Void> {
        return repository.actualizarEstado(id, request)
    }
}
