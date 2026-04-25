package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.*
import com.example.mantenimientofrontend.Model.TiempoTaller
import com.example.mantenimientofrontend.Repository.TiempoTallerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TiempoTallerViewModel : ViewModel() {

    private val repository = TiempoTallerRepository()

    private val _tiemposTaller = MutableLiveData<List<TiempoTaller>>(emptyList())
    val tiemposTaller: LiveData<List<TiempoTaller>> = _tiemposTaller

    private val _tiempoTaller = MutableLiveData<TiempoTaller>()
    val tiempoTaller: LiveData<TiempoTaller> = _tiempoTaller

    fun listar() {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _tiemposTaller.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _tiemposTaller.postValue(emptyList())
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
                _tiempoTaller.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(tiempoTaller: TiempoTaller) {
        viewModelScope.launch {
            try {
                repository.guardar(tiempoTaller)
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