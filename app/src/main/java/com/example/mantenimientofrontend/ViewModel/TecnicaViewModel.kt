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
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _tecnicas.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
            _tecnica.postValue(data)
        }
    }

    fun guardar(tecnica: Tecnica) {
        viewModelScope.launch {
            repository.guardar(tecnica)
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