package com.business.soilmoisture.data.model

data class Moisture(
    val analog: Double,
    val digital: Int,
    val timestamp: String
)