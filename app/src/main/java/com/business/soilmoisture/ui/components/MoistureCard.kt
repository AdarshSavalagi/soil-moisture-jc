package com.business.soilmoisture.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.business.soilmoisture.data.model.Moisture

@Composable
fun MoistureCard(item: Moisture) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(text = "Analog: ${item.analog}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Digital: ${item.digital}")
            Text(text = "Time: ${item.timestamp}")
        }
    }
}