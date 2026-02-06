package com.example.tfg_omniafit.ui.screens.sueno


import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SuenoScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("HOY", style = MaterialTheme.typography.labelLarge)
        Spacer(modifier = Modifier.height(32.dp))

        // Círculo central (Simulado)
        Box(
            modifier = Modifier
                .size(200.dp)
                .border(4.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("SIN DATOS", style = MaterialTheme.typography.headlineSmall)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Tarjetas de estadísticas
        StatCard(title = "DURACIÓN DEL SUEÑO", value = "--")
        Spacer(modifier = Modifier.height(8.dp))
        StatCard(title = "SIESTAS", value = "--")
    }
}

@Composable
fun StatCard(title: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(title)
            Text(value)
        }
    }
}