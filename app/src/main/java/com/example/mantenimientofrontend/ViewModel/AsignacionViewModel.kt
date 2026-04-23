package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.Asignacion
import com.example.mantenimientofrontend.Repository.AsignacionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AsignacionViewModel : ViewModel() {

    private val repository = AsignacionRepository()

    private val _asignaciones = MutableLiveData<List<Asignacion>>(emptyList())
    val asignaciones: MutableLiveData<List<Asignacion>> = _asignaciones

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _asignaciones.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
        }
    }

    fun guardar(asignacion: Asignacion) {
        viewModelScope.launch {
            repository.guardar(asignacion)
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