package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.*
import com.example.mantenimientofrontend.Model.Tecnico
import com.example.mantenimientofrontend.Repository.TecnicoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TecnicoViewModel : ViewModel() {

    private val repository = TecnicoRepository()

    private val _tecnicos = MutableLiveData<List<Tecnico>>(emptyList())
    val tecnicos: LiveData<List<Tecnico>> = _tecnicos

    private val _tecnico = MutableLiveData<Tecnico>()
    val tecnico: LiveData<Tecnico> = _tecnico

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _tecnicos.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
            _tecnico.postValue(data)
        }
    }

    fun guardar(tecnico: Tecnico) {
        viewModelScope.launch {
            repository.guardar(tecnico)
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