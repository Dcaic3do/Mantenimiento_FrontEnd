package com.example.mantenimientofrontend.ui.navigation

import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mantenimientofrontend.Screens.AsignacionScreen
import com.example.mantenimientofrontend.Screens.DashboardScreen
import com.example.mantenimientofrontend.Screens.MenuPrincipalScreen
import com.example.mantenimientofrontend.Screens.TipoTurnoScreen
import com.example.mantenimientofrontend.Screens.GestionSolicitudesScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screens.Dashboard.route) {
        composable(Screens.MenuPrincipal.route) {
            MenuPrincipalScreen(navController)
        }
        composable(Screens.TipoTurno.route) {
            TipoTurnoScreen(navController)
        }
        composable(Screens.Dashboard.route) {
            DashboardScreen(navController)
        }
        composable(Screens.GestionSolicitudes.route) {
            GestionSolicitudesScreen(navController)
        }
        composable(Screens.Asignacion.route) {
            AsignacionScreen(navController)
        }
    }
}