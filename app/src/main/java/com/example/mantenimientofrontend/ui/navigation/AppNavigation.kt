package com.example.mantenimientofrontend.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mantenimientofrontend.Screens.MenuPrincipalScreen
import com.example.mantenimientofrontend.Screens.TipoTurnoScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screens.TipoTurno.route) {
        composable(Screens.MenuPrincipal.route) {
            MenuPrincipalScreen(navController)
        }
        composable(Screens.TipoTurno.route) {
            TipoTurnoScreen(navController)
        }
    }
}