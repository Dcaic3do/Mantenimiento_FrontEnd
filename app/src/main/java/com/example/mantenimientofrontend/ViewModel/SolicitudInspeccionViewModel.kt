package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.SolicitudInspeccion
import com.example.mantenimientofrontend.Repository.SolicitudInspeccionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SolicitudInspeccionViewModel : ViewModel() {

    private val repository = SolicitudInspeccionRepository()

    private val _solicitudes = MutableLiveData<List<SolicitudInspeccion>>(emptyList())
    val solicitudes: LiveData<List<SolicitudInspeccion>> = _solicitudes

    private val _solicitud = MutableLiveData<SolicitudInspeccion>()
    val solicitud: LiveData<SolicitudInspeccion> = _solicitud

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _solicitudes.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
            _solicitud.postValue(data)
        }
    }

    fun guardar(solicitudInspeccion: SolicitudInspeccion) {
        viewModelScope.launch {
            repository.guardar(solicitudInspeccion)
            listar()
        }
    }

    fun eliminar(id: Long) {
        viewModelScope.launch {
            repository.eliminar(id)
            listar()
        }
    }
}
