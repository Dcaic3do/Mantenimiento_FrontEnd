package com.example.mantenimientofrontend.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Approval
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.mantenimientofrontend.ViewModel.AsignacionViewModel
import com.example.mantenimientofrontend.ViewModel.SolicitudInspeccionViewModel
import com.example.mantenimientofrontend.ViewModel.TecnicoViewModel
import com.example.mantenimientofrontend.ui.components.BarraSuperior
import com.example.mantenimientofrontend.ui.components.DrawerItem
import com.example.mantenimientofrontend.ui.components.MenuLateral
import com.example.mantenimientofrontend.ui.theme.*
import kotlinx.coroutines.launch
import kotlin.math.round

@Composable
fun DashboardScreen(
    navController: NavHostController,
    viewModel: SolicitudInspeccionViewModel = viewModel(),
    viewModel2: AsignacionViewModel = viewModel(),
    viewModel3: TecnicoViewModel = viewModel(),
) {

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val solicitudes by viewModel.solicitudes.observeAsState(emptyList())
    val asignaciones by viewModel2.asignaciones.observeAsState(emptyList())
    val tecnicos by viewModel3.tecnicos.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        viewModel.listar()
        viewModel2.listar()
        viewModel3.listar()
    }

    val pendientes = solicitudes.count { it.estado.equals("Pendiente", true) }
    val programadas = solicitudes.count { it.estado.equals("Programada", true) }
    val enEjecucion = solicitudes.count { it.estado.equals("En ejecucion", true) }
    val finalizadas = solicitudes.count { it.estado.equals("Finalizada", true) }

    val total = solicitudes.size
    val cumplimiento = if (total > 0) (finalizadas * 100) / total else 0
    val backlog = pendientes + programadas
    val tiempoTraslado =+ asignaciones.sumOf { it.tiempoTrasladoMin?.toDouble() ?: 0.0 }
    val tiempoProductivo = solicitudes.sumOf {
        (it.duracionEstimadaHrs?.toDouble() ?: 0.0) * 60 // 🔥 convertir a minutos
    }

    val tiempoDisponible = tecnicos.size * 540.0 // minutos

    val tecnicosOcupados = asignaciones
        .filter { it.estado == "En proceso" || it.estado == "Programada" }
        .flatMap { listOfNotNull(it.idTecnicoLider, it.idTecnicoAcompanante) }
        .toSet() // 🔥 elimina duplicados
        .size

    val utilizacion = if (tecnicos.isNotEmpty()) (tecnicosOcupados * 100) / tecnicos.size else 0
    val tiempoTotal = tiempoDisponible
    val tiempoNoProductivo = tiempoTotal - tiempoProductivo - tiempoTraslado
    val improductivo = if (tiempoTotal > 0.0)
        (tiempoNoProductivo * 100) / tiempoTotal
    else 0.0

    val noProductivo = round(improductivo)

    val menuItems = listOf(
        DrawerItem("Dashboard", "dashboard", Icons.Default.Menu),
        DrawerItem("Solicitudes", "solicitud_inspeccion", Icons.Default.Description),
        DrawerItem("Asignaciones", "asignaciones", Icons.Default.Edit)
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            MenuLateral(
                drawerState = drawerState,
                items = menuItems,
                onItemClick = { item ->
                    scope.launch { drawerState.close() }
                    navController.navigate(item.route)
                },
                currentRoute = "dashboard",
                headerText = "Menu",
                navController = navController
            )
        }
    ) {

        Scaffold(
            topBar = {
                BarraSuperior(
                    title = "Dashboard",
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    }
                )
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {

                Text(
                    "Estado del Sistema",
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryBlue
                )

                Spacer(modifier = Modifier.height(10.dp))

                Box(modifier = Modifier.weight(1f)) {
                    EstadoRow(pendientes, programadas, enEjecucion, finalizadas)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "Indicadores",
                    style = MaterialTheme.typography.titleMedium,
                    color = PrimaryBlue
                )

                Spacer(modifier = Modifier.height(10.dp))

                Box(modifier = Modifier.weight(1f)) {
                    KPIAvanzadoRow(
                        cumplimiento,
                        backlog,
                        utilizacion,
                        tiempoTraslado,
                        noProductivo
                    )
                }
            }
        }
    }
}

@Composable
fun EstadoRow(pendientes: Int, programadas: Int, enEjecucion: Int, finalizadas: Int) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            KPIItem("Pendientes", pendientes.toString(), Color(0xFF757575), Modifier.weight(1f))
            KPIItem("Programadas", programadas.toString(), SecondaryBlue, Modifier.weight(1f))
        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            KPIItem("En proceso", enEjecucion.toString(), WarningOrange, Modifier.weight(1f))
            KPIItem("Terminadas", finalizadas.toString(), SuccessGreen, Modifier.weight(1f))
        }
    }
}

@Composable
fun KPIAvanzadoRow(
    cumplimiento: Int,
    backlog: Int,
    utilizacion: Any,
    traslado: Double,
    noProductivo: Any
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            KPIItem("% Cumplimiento", "$cumplimiento%", PrimaryBlue, Modifier.weight(1f))
            KPIItem("Backlog", backlog.toString(), ErrorRed, Modifier.weight(1f))
        }

        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            KPIItem("Utilización", "$utilizacion%", SuccessGreen, Modifier.weight(1f))
            KPIItem("Traslado", "$traslado min", WarningOrange, Modifier.weight(1f))
            KPIItem("No prod.", "$noProductivo%", Color.DarkGray, Modifier.weight(1f))
        }
    }
}

@Composable
fun KPIItem(title: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxHeight()
            .padding(2.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, color = Color.White, style = MaterialTheme.typography.titleLarge)
            Text(
                title,
                color = Color.White.copy(alpha = 0.9f),
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1
            )
        }
    }
}

