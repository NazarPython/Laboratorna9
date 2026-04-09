package com.example.laboratorna9

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Date

@Composable
fun LocationScreen(viewModel: LocationViewModel) {
    val locations by viewModel.locations.collectAsState()
    val status by viewModel.status.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Статус: $status", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                modifier = Modifier.weight(1f),
                onClick = { viewModel.fetchAndSaveCurrentLocation() }
            ) { Text("Отримати позицію") }

            Button(
                modifier = Modifier.weight(1f),
                onClick = { viewModel.clearCache() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) { Text("Очистити") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(locations) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Широта: ${item.latitude}")
                        Text("Довгота: ${item.longitude}")
                        Text("Час: ${Date(item.timestamp)}", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}