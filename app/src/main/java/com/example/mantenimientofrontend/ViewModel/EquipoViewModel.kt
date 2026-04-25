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
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _equipos.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _equipos.postValue(emptyList())
                e.printStackTrace()
            }
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    repository.obtenerPorID(id)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(equipo: Equipo) {
        viewModelScope.launch {
            try {
                repository.guardar(equipo)
                listar()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun eliminar(id: Long) {
        viewModelScope.launch {
            try {
                repository.eliminar(id)
                listar()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}