package com.example.mantenimientofrontend.ui.navigation

sealed class Screens(val route: String) {
    object MenuPrincipal : Screens("menu_principal")
    object TipoTurno : Screens("tipo_turno")
}