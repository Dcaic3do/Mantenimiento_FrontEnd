package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.Grupo
import com.example.mantenimientofrontend.Repository.GrupoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class GrupoViewModel : ViewModel() {

    private val repository = GrupoRepository()

    private val _grupos = MutableLiveData<List<Grupo>>(emptyList())
    val grupos: MutableLiveData<List<Grupo>> = _grupos

    fun listar() {
        viewModelScope.launch {
            val data = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _grupos.postValue(data ?: emptyList())
        }
    }

    fun obtenerPorID(id: Long) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }
        }
    }

    fun guardar(grupo: Grupo) {
        viewModelScope.launch {
            repository.guardar(grupo)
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