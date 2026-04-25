package com.example.mantenimientofrontend.Screens

import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.mantenimientofrontend.Model.Equipo
import com.example.mantenimientofrontend.Model.EstadoRequest
import com.example.mantenimientofrontend.Model.Flota
import com.example.mantenimientofrontend.Model.SolicitudInspeccion
import com.example.mantenimientofrontend.Model.Tarea
import com.example.mantenimientofrontend.Model.Tecnica
import com.example.mantenimientofrontend.Model.Zona
import com.example.mantenimientofrontend.ViewModel.AsignacionViewModel
import com.example.mantenimientofrontend.ViewModel.EquipoViewModel
import com.example.mantenimientofrontend.ViewModel.FlotaViewModel
import com.example.mantenimientofrontend.ViewModel.SolicitudInspeccionViewModel
import com.example.mantenimientofrontend.ViewModel.TareaViewModel
import com.example.mantenimientofrontend.ViewModel.TecnicaViewModel
import com.example.mantenimientofrontend.ViewModel.TecnicoViewModel
import com.example.mantenimientofrontend.ViewModel.ZonaViewModel
import com.example.mantenimientofrontend.ui.components.BarraSuperior
import com.example.mantenimientofrontend.ui.components.DrawerItem
import com.example.mantenimientofrontend.ui.components.MenuLateral
import kotlinx.coroutines.launch
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GestionSolicitudesScreen(
    navController: NavHostController,
    viewModel: SolicitudInspeccionViewModel = viewModel(),
    asignacionVM: AsignacionViewModel = viewModel(),
    tecnicoVM: TecnicoViewModel = viewModel(),
    flotaVM: FlotaViewModel = viewModel(),
    equipoVM: EquipoViewModel = viewModel(),
    tareaVM: TareaViewModel = viewModel(),
    tecnicaVM: TecnicaViewModel = viewModel(),
    viewModel2: AsignacionViewModel = viewModel(),
    zonaVM: ZonaViewModel = viewModel()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    var codigoBusqueda by remember { mutableStateOf("") }
    val railState = remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var selectedSolicitud by remember { mutableStateOf<SolicitudInspeccion?>(null) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // Para el control de elementos expandidos
    val expandedItemIds = remember { mutableStateOf<Set<Long>>(emptySet()) }


    var isLoading by remember { mutableStateOf(false) }

    val solicitudes by viewModel.solicitudes.observeAsState(emptyList())
    val flotas by flotaVM.flotas.observeAsState(emptyList())
    val equipos by equipoVM.equipos.observeAsState(emptyList())
    val tareas by tareaVM.tareas.observeAsState(emptyList())
    val tecnicas by tecnicaVM.tecnicas.observeAsState(emptyList())
    val zonas by zonaVM.zonas.observeAsState(emptyList())

    // 🔥 GENERAR OT
    fun generarOT(): String {
        val ultimo = solicitudes.mapNotNull {
            it.ot.replace("OT", "").toIntOrNull()
        }.maxOrNull() ?: 160
        return "OT${ultimo + 1}"
    }

    // 🔥 CREAR SOLICITUD
    @RequiresApi(Build.VERSION_CODES.O)
    fun crearSolicitud(
        duracion: Float,
        equipo: Equipo,
        tarea: Tarea,
        tecnica: Tecnica,
        zona: Zona
    ): SolicitudInspeccion {

        return SolicitudInspeccion(
            idSolicitudInspeccion = null,
            idZona = zona.idZona!!,
            duracionEstimadaHrs = duracion,
            estado = "Pendiente",
            fechaSolicitada = LocalDateTime.now().toString(),
            ot = generarOT(),
            idEquipo = equipo.idEquipo!!,
            idFlota = equipo.idFlota,
            idTarea = tarea.idTarea!!,
            idTecnica = tecnica.idTecnica!!
        )
    }

    val menuItems = listOf(
        DrawerItem("Dashboard", "dashboard", Icons.Default.Menu),
        DrawerItem("Solicitudes", "solicitud_inspeccion", Icons.Default.Description),
        DrawerItem("Asignaciones", "asignaciones", Icons.Default.Edit)
    )

    LaunchedEffect(true) {
        viewModel.listar()
        flotaVM.listar()
        equipoVM.listar()
        tareaVM.listar()
        tecnicaVM.listar()
        zonaVM.listar()
    }

    // Filtrado mejorado para buscar tanto por ID como por OT
    val solicitudesFiltradas: List<SolicitudInspeccion> = solicitudes.filter {
        it.idSolicitudInspeccion?.toString()?.contains(codigoBusqueda, ignoreCase = true) == true ||
                it.ot.contains(codigoBusqueda, ignoreCase = true)
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            MenuLateral(
                drawerState = drawerState,
                items = menuItems,
                currentRoute = "solicitud_inspeccion",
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
                    title = "Gestion de Solicitudes",
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(
                                contentDescription = "Menú",
                                imageVector = Icons.Default.Menu,
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    })
            },
            floatingActionButton = {
                FloatingActionButton(onClick = {
                    showAddDialog = true
                }) { Icon(Icons.Default.Add, contentDescription = "Agregar Solicitud") }
            }) { padding ->
            Column(modifier = Modifier.padding(padding).padding(16.dp).fillMaxSize()) {
                Text(
                    text = "Lista de Solicitudes de Inspeccion",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                // Campo de búsqueda redondeado
                OutlinedTextField(
                    value = codigoBusqueda,
                    onValueChange = { codigoBusqueda = it },
                    label = { Text("Buscar Solicitud") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
                        .clip(RoundedCornerShape(24.dp)),
                    shape = RoundedCornerShape(24.dp)
                )
                if (solicitudesFiltradas.isEmpty()) {
                    Text(text = "No hay solicitudes disponibles.")
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            solicitudesFiltradas,
                            key = { it.idSolicitudInspeccion ?: 0L }
                        ) { solicitud ->
                            val isExpanded =
                                expandedItemIds.value.contains(solicitud.idSolicitudInspeccion ?: 0)
                            val rotationState by animateFloatAsState(
                                targetValue = if (isExpanded) 180f else 0f,
                                label = "rotation"
                            )

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    // Encabezado con nombre y botón de expandir
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                expandedItemIds.value = if (isExpanded) {
                                                    expandedItemIds.value - (solicitud.idSolicitudInspeccion?: 0)
                                                } else {
                                                    expandedItemIds.value + (solicitud.idSolicitudInspeccion                                                        ?: 0)
                                                }
                                            },
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = solicitud.ot,
                                            style =
                                                MaterialTheme.typography.titleLarge
                                        )
                                        Icon(
                                            imageVector = Icons.Default.ArrowDropDown,
                                            contentDescription = "Expandir",
                                            modifier = Modifier.rotate(rotationState)
                                        )
                                    }
                                    // Contenido expandible
                                    AnimatedVisibility(visible = isExpanded) {
                                        Column(
                                            modifier = Modifier.padding(top = 8.dp)
                                        ) {
                                            Divider(
                                                modifier = Modifier.padding(vertical = 8.dp)
                                            )
                                            Text(
                                                text = "OT: ${solicitud.ot}",
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = "Fecha solicitada: ${solicitud.fechaSolicitada}",
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = "Estado: ${solicitud.estado}",
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                            Spacer(modifier = Modifier.height(12.dp))
                                            Button(
                                                onClick = {
                                                    selectedSolicitud = solicitud
                                                    showEditDialog = true
                                                }
                                            )
                                            {
                                                Text("Editar estado")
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
        // 🔥 DIALOGO COMPLETO
        if (showAddDialog) {

            var duracion by remember { mutableStateOf("") }

            var flotaSeleccionada by remember { mutableStateOf<Flota?>(null) }
            var equipoSeleccionado by remember { mutableStateOf<Equipo?>(null) }
            var tareaSeleccionada by remember { mutableStateOf<Tarea?>(null) }
            var tecnicaSeleccionada by remember { mutableStateOf<Tecnica?>(null) }
            var zonaSeleccionada by remember { mutableStateOf<Zona?>(null) }

            var expandedFlota by remember { mutableStateOf(false) }
            var expandedEquipo by remember { mutableStateOf(false) }

            val equiposFiltrados = equipos.filter {
                it.idFlota == flotaSeleccionada?.idFlota
            }

            Log.d("DEBUG", "Flota seleccionada: ${flotaSeleccionada?.idFlota}")

            equipos.forEach {
                Log.d("DEBUG", "Equipo: ${it.nombre} - idFlota: ${it.idFlota}")
            }

            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text("Nueva Solicitud") },

                text = {
                    Column {

                        // 🔹 DURACION
                        OutlinedTextField(
                            value = duracion,
                            onValueChange = { duracion = it },
                            label = { Text("Duración (hrs)") }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        // 🔹 FLOTA
                        ExposedDropdownMenuBox(
                            expanded = expandedFlota,
                            onExpandedChange = { expandedFlota = !expandedFlota }
                        ) {
                            TextField(
                                value = flotaSeleccionada?.nombre ?: "",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Flota") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expandedFlota)
                                },
                                modifier = Modifier.menuAnchor().fillMaxWidth()
                            )

                            ExposedDropdownMenu(
                                expanded = expandedFlota,
                                onDismissRequest = { expandedFlota = false }
                            ) {
                                flotas.forEach {
                                    DropdownMenuItem(
                                        text = { Text(it.nombre) },
                                        onClick = {
                                            flotaSeleccionada = it
                                            equipoSeleccionado = null
                                            expandedFlota = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // 🔹 EQUIPO DEPENDIENTE
                        ExposedDropdownMenuBox(
                            expanded = expandedEquipo,
                            onExpandedChange = { expandedEquipo = !expandedEquipo }
                        ) {
                            TextField(
                                value = equipoSeleccionado?.nombre ?: "",
                                onValueChange = {},
                                readOnly = true,
                                enabled = flotaSeleccionada != null,
                                label = { Text("Equipo") },
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expandedEquipo)
                                },
                                modifier = Modifier.menuAnchor().fillMaxWidth()
                            )
                            ExposedDropdownMenu(
                                expanded = expandedEquipo,
                                onDismissRequest = { expandedEquipo = false }
                            ) {
                                equiposFiltrados.forEach {
                                    DropdownMenuItem(
                                        text = { Text(it.nombre) },
                                        onClick = {
                                            equipoSeleccionado = it
                                            expandedEquipo = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // 🔹 TAREA
                        DropdownSimple("Tarea", tareas.map { it.nombre }) {
                            tareaSeleccionada = tareas.first { t -> t.nombre == it }
                        }

                        // 🔹 TECNICA
                        DropdownSimple("Técnica", tecnicas.map { it.nombre }) {
                            tecnicaSeleccionada = tecnicas.first { t -> t.nombre == it }
                        }

                        // 🔹 ZONA
                        DropdownSimple("Zona", zonas.map { it.nombre }) {
                            zonaSeleccionada = zonas.first { z -> z.nombre == it }
                        }
                    }
                },

                confirmButton = {
                    TextButton(onClick = {

                        if (
                            duracion.isEmpty() ||
                            flotaSeleccionada == null ||
                            equipoSeleccionado == null ||
                            tareaSeleccionada == null ||
                            tecnicaSeleccionada == null ||
                            zonaSeleccionada == null
                        ) {
                            Toast.makeText(
                                context,
                                "Completa todos los campos",
                                Toast.LENGTH_SHORT
                            )
                                .show()
                            return@TextButton
                        }

                        val nueva = crearSolicitud(
                            duracion.toFloat(),
                            equipoSeleccionado!!,
                            tareaSeleccionada!!,
                            tecnicaSeleccionada!!,
                            zonaSeleccionada!!
                        )

                        scope.launch {
                            Log.d("DEBUG_SOLICITUD", "Enviando solicitud: $nueva")
                            viewModel.guardar(nueva)
                            viewModel.listar()
                            asignacionVM.ejecutarAsignacion()
                            Toast.makeText(context, "Solicitud creada", Toast.LENGTH_SHORT)
                                .show()
                        }

                        showAddDialog = false

                    }) {
                        Text("Guardar")
                    }
                },

                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }

        if (showEditDialog && selectedSolicitud != null) {
            SolicitudDialog(
                solicitud = selectedSolicitud!!,
                onDismiss = {
                    showEditDialog = false
                },
                onSave = { solicitudActualizada ->

                    scope.launch {
                        try {

                            val response = viewModel.actualizarEstado(
                                solicitudActualizada.idSolicitudInspeccion!!,
                                EstadoRequest(solicitudActualizada.estado)
                            )

                            // ✅ VALIDACIÓN REAL
                            if (!response.isSuccessful) {
                                Toast.makeText(
                                    context,
                                    "Error al actualizar: ${response.code()}",
                                    Toast.LENGTH_SHORT
                                ).show()
                                return@launch
                            }

                            // ✅ REFRESCAR DATOS
                            viewModel.listar()
                            viewModel2.ejecutarAsignacion()

                            Toast.makeText(
                                context,
                                "Estado actualizado correctamente",
                                Toast.LENGTH_SHORT
                            ).show()

                            // ✅ CERRAR DIALOGO SOLO SI TODO SALE BIEN
                            showEditDialog = false

                        } catch (e: Exception) {
                            e.printStackTrace()

                            Toast.makeText(
                                context,
                                "Error: ${e.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownSimple(label: String, opciones: List<String>, onSelect: (String) -> Unit) {

    var expanded by remember { mutableStateOf(false) }
    var seleccionado by remember { mutableStateOf("") }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        TextField(
            value = seleccionado,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded)
            },
            modifier = Modifier.menuAnchor().fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            opciones.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = {
                        seleccionado = it
                        onSelect(it)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolicitudDialog(
    solicitud: SolicitudInspeccion,
    onDismiss: () -> Unit,
    onSave: (SolicitudInspeccion) -> Unit
) {

    var estado by remember { mutableStateOf(solicitud.estado) }
    var expanded by remember { mutableStateOf(false) }

    val estadosDisponibles = listOf(
        "Pendiente",
        "En ejecucion",
        "Finalizada"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Actualizar Estado") },

        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 8.dp)
            ) {

                TextField(
                    value = solicitud.ot,
                    onValueChange = {},
                    label = { Text("OT") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = solicitud.fechaSolicitada,
                    onValueChange = {},
                    label = { Text("Fecha solicitada") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = solicitud.duracionEstimadaHrs.toString(),
                    onValueChange = {},
                    label = { Text("Duración (hrs)") },
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 🔹 ESTADO EDITABLE
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {

                    TextField(
                        value = estado,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Estado") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        estadosDisponibles.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item) },
                                onClick = {
                                    estado = item
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        },

        confirmButton = {
            TextButton(
                onClick = {
                    val solicitudActualizada = solicitud.copy(
                        estado = estado
                    )
                    onSave(solicitudActualizada)
                }
            ) {
                Text("Guardar")
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}





