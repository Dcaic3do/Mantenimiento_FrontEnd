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

    fun listarTipoTurnos() {
        viewModelScope.launch {
            val tipoTurnoList = withContext(Dispatchers.IO) {
                repository.listar()
            }
            _tipoTurnos.postValue(tipoTurnoList ?: emptyList())
        }
    }
}