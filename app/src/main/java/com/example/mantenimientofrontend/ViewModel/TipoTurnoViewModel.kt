package com.example.mantenimientofrontend.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mantenimientofrontend.Model.TipoTurno
import com.example.mantenimientofrontend.Repository.TipoTurnoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TipoTurnoViewModel : ViewModel() {
    private val repository = TipoTurnoRepository()

    private val _tipoTurnos = MutableLiveData<List<TipoTurno>>(emptyList())
    val tipoTurnos: MutableLiveData<List<TipoTurno>> = _tipoTurnos

    fun listar() {
        viewModelScope.launch {
            try {
                val tipoTurnoList = withContext(Dispatchers.IO) {
                    repository.listar()
                }
                _tipoTurnos.postValue(tipoTurnoList ?: emptyList())
            } catch (e: Exception) {
                _tipoTurnos.postValue(emptyList())
                e.printStackTrace()
            }
        }
    }

    fun obtenerPorI(id: Long) {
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

    fun guardar(tipoTurno: TipoTurno) {
        viewModelScope.launch {
            try {
                repository.guardar(tipoTurno)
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