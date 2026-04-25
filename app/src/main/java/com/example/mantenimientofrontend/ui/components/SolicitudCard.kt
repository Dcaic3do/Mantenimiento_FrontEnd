package com.example.mantenimientofrontend.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mantenimientofrontend.Model.SolicitudInspeccion
import com.example.mantenimientofrontend.ui.theme.*
import com.example.mantenimientofrontend.ui.theme.ErrorRed
import com.example.mantenimientofrontend.ui.theme.SecondaryBlue
import com.example.mantenimientofrontend.ui.theme.SuccessGreen
import com.example.mantenimientofrontend.ui.theme.WarningOrange


@Composable
fun SolicitudCard(solicitud: SolicitudInspeccion) {

    val estadoColor = getEstadoColor(solicitud.estado)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(modifier = Modifier.padding(12.dp)) {

            Text(
                text = "ID: ${solicitud.idSolicitudInspeccion}",
                style = MaterialTheme.typography.labelSmall
            )

            Text(
                text = solicitud.idTarea.toString(),
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text("Estado")

                Box(
                    modifier = Modifier
                        .background(estadoColor, shape = MaterialTheme.shapes.small)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        solicitud.estado,
                        color = Color.White
                    )
                }
            }
        }
    }
}

fun getEstadoColor(estado: String): Color {
    return when (estado) {
        "Finalizada" -> SuccessGreen
        "En ejecución" -> WarningOrange
        "Programada" -> SecondaryBlue
        "Crítica" -> ErrorRed
        else -> Color.Gray
    }
}