package com.business.soilmoisture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.business.soilmoisture.data.remote.ApiService
import com.business.soilmoisture.data.repository.MoistureRepository
import com.business.soilmoisture.ui.screen.HomeScreen
import com.business.soilmoisture.viewmodel.MoistureViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val retrofit = Retrofit.Builder()
            .baseUrl("https://soil-moisture.merc.org.in/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)
        val repo = MoistureRepository(api)
        val viewModel = MoistureViewModel(repo)

        setContent {
            HomeScreen(viewModel)
        }
    }
}