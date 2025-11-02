package com.business.soilmoisture.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.business.soilmoisture.data.model.Moisture
import com.business.soilmoisture.data.repository.MoistureRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MoistureViewModel(private val repository: MoistureRepository) : ViewModel() {

    private val _readings = MutableStateFlow<List<Moisture>>(emptyList())
    val readings = _readings.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                try {
                    _readings.value = repository.getMoistureData()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                delay(2000) // Refresh every 5s
            }
        }
    }
}