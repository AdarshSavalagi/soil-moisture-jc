package com.business.soilmoisture.data.remote

import com.business.soilmoisture.data.model.Moisture
import retrofit2.http.GET
import retrofit2.http.Query

data class MoistureResponse(
    val page: Int,
    val totalPages: Int,
    val totalRecords: Int,
    val data: List<Moisture>
)

interface ApiService {
    @GET("api/moisture")
    suspend fun getMoistureData(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 10
    ): MoistureResponse
}