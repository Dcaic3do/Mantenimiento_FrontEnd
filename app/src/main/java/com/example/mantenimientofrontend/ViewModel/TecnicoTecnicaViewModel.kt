package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.TecnicoTecnica
import com.example.mantenimientofrontend.Repository.TecnicoTecnicaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TecnicoTecnicaViewModel : ViewModel() {

    private val repository = TecnicoTecnicaRepository()

    private val _tecnicoTecnicas = MutableLiveData<List<TecnicoTecnica>>(emptyList())
    val tecnicoTecnicas: LiveData<List<TecnicoTecnica>> = _tecnicoTecnicas

    private val _tecnicoTecnica = MutableLiveData<TecnicoTecnica>()
    val tecnicoTecnica: LiveData<TecnicoTecnica> = _tecnicoTecnica

    fun listar() {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _tecnicoTecnicas.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _tecnicoTecnicas.postValue(emptyList())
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
                _tecnicoTecnica.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(tecnicoTecnica: TecnicoTecnica) {
        viewModelScope.launch {
            try {
                repository.guardar(tecnicoTecnica)
                listar() // refresca la lista automáticamente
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