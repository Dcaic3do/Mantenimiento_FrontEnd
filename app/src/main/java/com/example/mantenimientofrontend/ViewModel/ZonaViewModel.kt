package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.*
import com.example.mantenimientofrontend.Model.Zona
import com.example.mantenimientofrontend.Repository.ZonaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ZonaViewModel : ViewModel() {

    private val repository = ZonaRepository()

    private val _zonas = MutableLiveData<List<Zona>>(emptyList())
    val zonas: LiveData<List<Zona>> = _zonas

    private val _zona = MutableLiveData<Zona>()
    val zona: LiveData<Zona> = _zona

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _zonas.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
            _zona.postValue(data)
        }
    }

    fun guardar(zona: Zona) {
        viewModelScope.launch {
            repository.guardar(zona)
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