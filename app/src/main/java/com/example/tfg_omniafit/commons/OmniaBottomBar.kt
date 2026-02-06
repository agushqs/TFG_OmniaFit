package com.example.tfg_omniafit.commons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.tfg_omniafit.navigation.Destinos

@Composable
fun OmniaBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    NavigationBar {
        // Botón Inicio
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            selected = currentRoute == Destinos.Inicio.ruta || currentRoute?.startsWith("inicio") == true,
            onClick = { onNavigate(Destinos.Inicio.ruta) }
        )
        // Botón Rutinas
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = "Rutinas") },
            selected = currentRoute == Destinos.Rutinas.ruta || currentRoute?.startsWith("rutinas") == true,
            onClick = {onNavigate(Destinos.Rutinas.ruta)}
        )

        // TODO: RESTO DE BOTONES
    }
}