package com.example.mantenimientofrontend.Screens

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.mantenimientofrontend.ViewModel.AsignacionViewModel
import com.example.mantenimientofrontend.ViewModel.EquipoViewModel
import com.example.mantenimientofrontend.ViewModel.SolicitudInspeccionViewModel
import com.example.mantenimientofrontend.ViewModel.TecnicoViewModel
import com.example.mantenimientofrontend.ViewModel.TurnoViewModel
import com.example.mantenimientofrontend.ui.components.BarraSuperior
import com.example.mantenimientofrontend.ui.components.DrawerItem
import com.example.mantenimientofrontend.ui.components.MenuLateral
import kotlinx.coroutines.launch

@Composable
fun AsignacionScreen(
    navController: NavHostController,
    viewModel: AsignacionViewModel = viewModel(),
    viewModel2: SolicitudInspeccionViewModel = viewModel(),
    viewModel3: TecnicoViewModel = viewModel()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    val asignaciones by viewModel.asignaciones.observeAsState(emptyList())
    val solicitudes by viewModel2.solicitudes.observeAsState(emptyList())
    val tecnicos by viewModel3.tecnicos.observeAsState(emptyList())

    val tecnicosMap = tecnicos.associateBy { it.idTecnico }
    val solicitudesMap = solicitudes.associateBy { it.idSolicitudInspeccion }

    var isLoading by remember { mutableStateOf(false) }

    // Menú lateral
    val menuItems = listOf(
        DrawerItem("Dashboard", "dashboard", Icons.Default.Menu),
        DrawerItem("Solicitudes", "solicitud_inspeccion", Icons.Default.Description),
        DrawerItem("Asignaciones", "asignaciones", Icons.Default.Edit)
    )

    LaunchedEffect(true) {
        viewModel.listar()
        viewModel.cargarDatos()
        viewModel2.listar()
        viewModel3.listar()
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            MenuLateral(
                drawerState = drawerState,
                items = menuItems,
                currentRoute = "asignaciones",
                headerText = "Menú",
                navController = navController,
                onItemClick = { item ->
                    scope.launch { drawerState.close() }
                    navController.navigate(item.route)
                }
            )
        }
    ) {

        Scaffold(
            topBar = {
                BarraSuperior(
                    title = "Asignaciones",
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        scope.launch {
                            isLoading = true

                            try {
                                viewModel.ejecutarAsignacion()
                                viewModel.listar()

                                Toast.makeText(
                                    context,
                                    "Asignación automática ejecutada",
                                    Toast.LENGTH_SHORT
                                ).show()

                            } catch (e: Exception) {
                                Toast.makeText(
                                    context,
                                    "Error al ejecutar asignación",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                            isLoading = false
                        }
                    }
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Ejecutar asignación")
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxSize()
            ) {

                Text(
                    text = "Lista de Asignaciones",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (isLoading) {
                    CircularProgressIndicator()
                } else {

                    if (asignaciones.isEmpty()) {
                        Text("No hay asignaciones registradas.")
                    } else {

                        LazyColumn(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(asignaciones) { asignacion ->

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                    elevation = CardDefaults.cardElevation(4.dp)
                                ) {

                                    Column(modifier = Modifier.padding(16.dp)) {

                                        // 🔹 Encabezado
                                        Text(
                                            text = "Asignación #${asignacion.idAsignacion ?: "N/A"}",
                                            style = MaterialTheme.typography.titleLarge
                                        )

                                        // 🔹 Información principal
                                        val solicitud = solicitudesMap[asignacion.idSolicitud]?.ot ?: "Sin OT"

                                        val tecnicoLider = tecnicosMap[asignacion.idTecnicoLider]?.nombre ?: "Sin técnico"

                                        val tecnicoAcompanante = asignacion.idTecnicoAcompanante?.let {
                                            tecnicosMap[it]?.nombre
                                        } ?: "Ninguno"

                                        Text("Orden de Trabajo: $solicitud")
                                        Text("Técnico líder: $tecnicoLider")
                                        Text("Técnico acompañante: $tecnicoAcompanante")

                                        // 🔹 Programación
                                        Text("Fecha programada: ${asignacion.fechaProgramada}")
                                        Text("Hora inicio: ${asignacion.horaInicioProgramada}")
                                        Text("Hora fin: ${asignacion.horaFinProgramada}")

                                        // 🔹 Logística
                                        Text("Tiempo traslado: ${asignacion.tiempoTrasladoMin} min")

                                        Spacer(modifier = Modifier.height(8.dp))

                                        // 🔹 Estado
                                        val colorEstado = when (asignacion.estado?.lowercase()) {
                                            "programadas" -> MaterialTheme.colorScheme.primary
                                            "en ejecución" -> MaterialTheme.colorScheme.tertiary
                                            "finalizada" -> MaterialTheme.colorScheme.secondary
                                            else -> MaterialTheme.colorScheme.outline
                                        }

                                        Text(
                                            text = "Estado: ${asignacion.estado}",
                                            color = colorEstado,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}