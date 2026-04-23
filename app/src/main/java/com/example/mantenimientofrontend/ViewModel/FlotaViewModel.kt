package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.Flota
import com.example.mantenimientofrontend.Repository.FlotaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FlotaViewModel : ViewModel() {

    private val repository = FlotaRepository()

    private val _flotas = MutableLiveData<List<Flota>>(emptyList())
    val flotas: MutableLiveData<List<Flota>> = _flotas

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _flotas.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
        }
    }

    fun guardar(flota: Flota) {
        viewModelScope.launch {
            repository.guardar(flota)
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