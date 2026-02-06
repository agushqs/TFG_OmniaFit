package com.example.tfg_omniafit.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.tfg_omniafit.ui.screens.inicio.InicioScreen
import com.example.tfg_omniafit.ui.screens.nutricion.NutricionScreen
import com.example.tfg_omniafit.ui.screens.perfil.PerfilScreen
import com.example.tfg_omniafit.ui.screens.rutinas.RutinasScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Destinos.Inicio.ruta
    ) {
        //INICIO SCREEN
        composable(Destinos.Inicio.ruta) {
            InicioScreen()
        }

        //RUTINAS SCREEN
        composable(Destinos.Rutinas.ruta){
            RutinasScreen()
        }

        //NUTRICION SCREEN
        composable(Destinos.Nutricion.ruta){
            NutricionScreen()
        }

        //PERFIL SCREEN
        composable(Destinos.Perfil.ruta){
            PerfilScreen()
        }
    }
}