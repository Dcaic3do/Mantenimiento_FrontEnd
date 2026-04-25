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
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _flotas.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _flotas.postValue(emptyList())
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

    fun guardar(flota: Flota) {
        viewModelScope.launch {
            try {
                repository.guardar(flota)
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