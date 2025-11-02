package com.business.soilmoisture.data.repository

import com.business.soilmoisture.data.model.Moisture
import com.business.soilmoisture.data.remote.ApiService

class MoistureRepository(private val api: ApiService) {
    suspend fun getMoistureData(): List<Moisture> {
        return api.getMoistureData(limit = 10).data
    }
}