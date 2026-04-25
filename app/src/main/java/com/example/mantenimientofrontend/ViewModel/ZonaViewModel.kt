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
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _zonas.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _zonas.postValue(emptyList())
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
                _zona.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(zona: Zona) {
        viewModelScope.launch {
            try {
                repository.guardar(zona)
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