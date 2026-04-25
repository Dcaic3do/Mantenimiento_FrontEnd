package com.example.mantenimientofrontend.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController

data class DrawerItem(
    val title: String,
    val route: String,
    val icon: ImageVector
)

@Composable
fun MenuLateral(
    items: List<DrawerItem>,
    currentRoute: String,
    onItemClick: (DrawerItem) -> Unit,
    headerText: String = "Mantenimiento",
    navController: NavHostController,
    drawerState: DrawerState
) {
    ModalDrawerSheet {

        // 🔷 HEADER
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = headerText,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Sistema de gestión de mantenimiento",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }

        Divider()

        // 🔷 MENÚ PRINCIPAL
        items.forEach { item ->

            val isSelected = currentRoute == item.route

            NavigationDrawerItem(
                label = {
                    Text(
                        text = item.title,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,
                        tint = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray
                    )
                },
                selected = isSelected,
                onClick = { onItemClick(item) },
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                colors = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                )
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Divider()

        // 🔷 FOOTER (opcional)
        NavigationDrawerItem(
            label = { Text("Cerrar sesión") },
            icon = {
                Icon(
                    imageVector = Icons.Default.ExitToApp,
                    contentDescription = "Salir"
                )
            },
            selected = false,
            onClick = { /* logout */ },
            modifier = Modifier.padding(12.dp)
        )
    }
}