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
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _tiemposTaller.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
            _tiempoTaller.postValue(data)
        }
    }

    fun guardar(tiempoTaller: TiempoTaller) {
        viewModelScope.launch {
            repository.guardar(tiempoTaller)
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