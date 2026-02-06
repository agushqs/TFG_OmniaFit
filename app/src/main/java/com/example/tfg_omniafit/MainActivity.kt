package com.example.tfg_omniafit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.tfg_omniafit.commons.OmniaBottomBar
import com.example.tfg_omniafit.commons.OmniaTopBar
import com.example.tfg_omniafit.navigation.Destinos
import com.example.tfg_omniafit.navigation.NavGraph
import com.example.tfg_omniafit.ui.theme.TFG_OmniaFitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme{
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            OmniaTopBar(
                mostrarFlechaAtras = true,
                onBackClick = { navController.popBackStack() }
            )
        },
        bottomBar = {
            OmniaBottomBar(
                currentRoute = currentRoute,
                    onNavigate = {ruta -> if (ruta == Destinos.Inicio.ruta) {
                        navController.navigate(ruta) {
                            popUpTo(Destinos.Inicio.ruta) { inclusive = true }
                        }
                    } else if (currentRoute != ruta) {
                        navController.navigate(ruta)
                }
                }
            )
        }
    ) {
        innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            NavGraph(navController = navController)
        }
    }
}
