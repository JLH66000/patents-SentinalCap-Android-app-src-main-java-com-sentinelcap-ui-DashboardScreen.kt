package com.sentinelcap.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.sentinelcap.network.ConnectionType

@Composable
fun DashboardScreen(
    currentRegion: String,
    threats: List<String>,
    connectionType: ConnectionType,
    onStartMonitoring: () -> Unit,
    onSimulateThreat: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Sentinel Cap",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        ConnectivityStatus(connectionType = connectionType)

        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Current Region: $currentRegion", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Active Regional Threats:")
                threats.forEach { threat ->
                    Text("• $threat")
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = onStartMonitoring) {
            Text("Start Monitoring")
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(onClick = onSimulateThreat) {
            Text("Simulate Threat (Test)")
        }
    }
}

@Composable
fun ConnectivityStatus(connectionType: ConnectionType) {
    val (text, color) = when (connectionType) {
        ConnectionType.STARLINK -> "Connected via Starlink (Remote)" to Color(0xFF4CAF50)
        ConnectionType.WIFI -> "Connected via WiFi" to Color(0xFF2196F3)
        ConnectionType.CELLULAR -> "Connected via Cellular" to Color(0xFFFF9800)
        ConnectionType.NONE -> "No Connection" to Color.Red
        else -> "Checking connection..." to Color.Gray
    }

    Text(
        text = text,
        color = color,
        style = MaterialTheme.typography.bodyMedium
    )
}
