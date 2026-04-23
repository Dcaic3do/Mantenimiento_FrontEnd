package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.Equipo
import com.example.mantenimientofrontend.Repository.EquipoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EquipoViewModel : ViewModel() {

    private val repository = EquipoRepository()

    private val _equipos = MutableLiveData<List<Equipo>>(emptyList())
    val equipos: MutableLiveData<List<Equipo>> = _equipos

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _equipos.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
        }
    }

    fun guardar(equipo: Equipo) {
        viewModelScope.launch {
            repository.guardar(equipo)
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