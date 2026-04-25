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
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _grupos.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _grupos.postValue(emptyList())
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

    fun guardar(grupo: Grupo) {
        viewModelScope.launch {
            try {
                repository.guardar(grupo)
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