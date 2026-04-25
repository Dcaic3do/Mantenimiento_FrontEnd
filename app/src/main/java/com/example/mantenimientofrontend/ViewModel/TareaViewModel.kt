package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.*
import com.example.mantenimientofrontend.Model.Tarea
import com.example.mantenimientofrontend.Repository.TareaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TareaViewModel : ViewModel() {

    private val repository = TareaRepository()

    private val _tareas = MutableLiveData<List<Tarea>>(emptyList())
    val tareas: LiveData<List<Tarea>> = _tareas

    private val _tarea = MutableLiveData<Tarea>()
    val tarea: LiveData<Tarea> = _tarea

    fun listar() {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _tareas.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _tareas.postValue(emptyList())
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
                _tarea.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(tarea: Tarea) {
        viewModelScope.launch {
            try {
                repository.guardar(tarea)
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