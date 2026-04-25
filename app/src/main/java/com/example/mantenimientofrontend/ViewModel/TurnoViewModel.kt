package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.*
import com.example.mantenimientofrontend.Model.Turno
import com.example.mantenimientofrontend.Repository.TurnoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TurnoViewModel : ViewModel() {

    private val repository = TurnoRepository()

    private val _turnos = MutableLiveData<List<Turno>>(emptyList())
    val turnos: LiveData<List<Turno>> = _turnos

    private val _turno = MutableLiveData<Turno>()
    val turno: LiveData<Turno> = _turno

    fun listar() {
        viewModelScope.launch {
            try {
                val data = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _turnos.postValue(data ?: emptyList())
            } catch (e: Exception) {
                _turnos.postValue(emptyList())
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
                _turno.postValue(data)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun guardar(turno: Turno) {
        viewModelScope.launch {
            try {
                repository.guardar(turno)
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