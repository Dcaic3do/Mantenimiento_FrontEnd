package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.*
import com.example.mantenimientofrontend.Model.TiempoTraslado
import com.example.mantenimientofrontend.Repository.TiempoTrasladoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TiempoTrasladoViewModel : ViewModel() {

    private val repository = TiempoTrasladoRepository()

    private val _tiemposTraslado = MutableLiveData<List<TiempoTraslado>>(emptyList())
    val tiemposTraslado: LiveData<List<TiempoTraslado>> = _tiemposTraslado

    private val _tiempoTraslado = MutableLiveData<TiempoTraslado>()
    val tiempoTraslado: LiveData<TiempoTraslado> = _tiempoTraslado

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _tiemposTraslado.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
            _tiempoTraslado.postValue(data)
        }
    }

    fun guardar(tiempoTraslado: TiempoTraslado) {
        viewModelScope.launch {
            repository.guardar(tiempoTraslado)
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