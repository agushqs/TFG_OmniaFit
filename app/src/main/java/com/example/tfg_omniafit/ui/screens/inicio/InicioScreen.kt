package com.example.tfg_omniafit.ui.screens.inicio

// Archivo: ui/screens/HomeScreen.kt
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InicioScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("OmniaFit", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(20.dp))

        // Simulación de tarjeta de Novedades
        Card(
            modifier = Modifier.fillMaxWidth().height(150.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Novedades: Nueva función Premium")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Noticias", style = MaterialTheme.typography.titleMedium, modifier = Modifier.align(Alignment.Start))
        // Aquí iría una LazyColumn con noticias
        Text("• Alimentación saludable...")
        Text("• Rutinas de verano...")
    }
}