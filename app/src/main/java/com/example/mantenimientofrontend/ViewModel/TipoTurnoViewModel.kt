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
            val tipoTurnoList = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _tipoTurnos.postValue(tipoTurnoList ?: emptyList())
        }
    }

    fun obtenerPorI(id: Long) {
        viewModelScope.launch {
            val tipoTurno = withContext(Dispatchers.IO) {
                repository.obtenerPorID(id)
            }

        }
    }

    fun guardar(tipoTurno: TipoTurno) {
        viewModelScope.launch {
            repository.guardar(tipoTurno)
            listar() // <-- Esto es clave para que la UI se actualice
        }
    }

    fun eliminar(id: Long) {
        viewModelScope.launch {
            repository.eliminar(id)
            listar() // <-- Igualmente aquí
        }
    }
}