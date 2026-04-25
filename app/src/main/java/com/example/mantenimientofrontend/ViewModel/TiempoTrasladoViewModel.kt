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
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _tiemposTraslado.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _tiemposTraslado.postValue(emptyList())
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
                _tiempoTraslado.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(tiempoTraslado: TiempoTraslado) {
        viewModelScope.launch {
            try {
                repository.guardar(tiempoTraslado)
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