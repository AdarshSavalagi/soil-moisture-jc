package com.business.soilmoisture.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.business.soilmoisture.ui.components.MoistureCard
import com.business.soilmoisture.viewmodel.MoistureViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: MoistureViewModel) {
    val readings by viewModel.readings.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Soil Moisture Monitor") })
        }
    ) { padding ->
        if (readings.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                items(readings) { item ->
                    MoistureCard(item)
                }
            }
        }
    }
}