package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.*
import com.example.mantenimientofrontend.Model.Tecnica
import com.example.mantenimientofrontend.Repository.TecnicaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TecnicaViewModel : ViewModel() {

    private val repository = TecnicaRepository()

    private val _tecnicas = MutableLiveData<List<Tecnica>>(emptyList())
    val tecnicas: LiveData<List<Tecnica>> = _tecnicas

    private val _tecnica = MutableLiveData<Tecnica>()
    val tecnica: LiveData<Tecnica> = _tecnica

    fun listar() {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _tecnicas.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _tecnicas.postValue(emptyList())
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
                _tecnica.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(tecnica: Tecnica) {
        viewModelScope.launch {
            try {
                repository.guardar(tecnica)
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