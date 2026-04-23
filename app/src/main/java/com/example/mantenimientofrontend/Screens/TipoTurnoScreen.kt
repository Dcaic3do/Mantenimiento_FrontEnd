package com.example.mantenimientofrontend.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.mantenimientofrontend.Model.TipoTurno
import com.example.mantenimientofrontend.ViewModel.TipoTurnoViewModel

@Composable
fun TipoTurnoScreen(
    navController: NavHostController,
    viewModel: TipoTurnoViewModel = viewModel()
) {

    val tipoTurnos by viewModel.tipoTurnos.observeAsState(emptyList())

    // Cargar datos al iniciar
    LaunchedEffect(Unit) {
        viewModel.listarTipoTurnos()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text(
            text = "Tipos de Turno",
            style = MaterialTheme.typography.titleLarge
        )

        LazyColumn {
            items(tipoTurnos) { turno ->
                TipoTurnoItem(turno)
            }
        }
    }
}
@Composable
fun TipoTurnoItem(turno: TipoTurno) {

    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(text = "Tipo: ${turno.tipo}")

            Text(text = "Hora inicio: ${turno.horaInicio}")

            Text(text = "Hora fin: ${turno.horaFin}")
        }
    }
}