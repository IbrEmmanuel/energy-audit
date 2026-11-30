package com.solarview.app.data.repository

import com.solarview.app.data.api.SolarApi
import com.solarview.app.data.model.DailyProduction
import com.solarview.app.data.model.DashboardData
import com.solarview.app.data.model.HourlyProduction
import com.solarview.app.data.model.SolarSystem
import kotlinx.coroutines.delay
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class SolarRepository(
    private val apiBaseUrl: String = "http://10.0.2.2:3001/"
) {
    private val api: SolarApi? by lazy {
        try {
            Retrofit.Builder()
                .baseUrl(apiBaseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(SolarApi::class.java)
        } catch (_: Exception) {
            null
        }
    }

    suspend fun getDashboard(): DashboardData {
        return try {
            val response = api?.getDashboard()
            if (response != null) {
                DashboardData(response.system, response.weekly, response.hourly)
            } else {
                mockDashboard()
            }
        } catch (_: Exception) {
            delay(300)
            mockDashboard()
        }
    }

    private fun mockDashboard(): DashboardData {
        val system = SolarSystem(
            id = "main",
            name = "Main Solar System",
            deviceCount = 3,
            currentPowerKw = 5.62,
            maxPowerKw = 10.0,
            changeVsYesterdayPercent = 12.0,
            weather = "Clear Sky",
            imageUrl = "https://images.unsplash.com/photo-1509391366360-2e959784a276?w=800"
        )
        val weekly = listOf(
            DailyProduction("Mon", 4.2),
            DailyProduction("Tue", 4.8),
            DailyProduction("Wed", 5.1),
            DailyProduction("Thu", 5.62, isToday = true),
            DailyProduction("Fri", 4.9)
        )
        val hourly = listOf(
            HourlyProduction("12 AM", 0.0),
            HourlyProduction("2 AM", 0.0),
            HourlyProduction("4 AM", 0.1),
            HourlyProduction("6 AM", 0.8),
            HourlyProduction("8 AM", 2.4),
            HourlyProduction("10 AM", 4.8),
            HourlyProduction("12 PM", 7.2),
            HourlyProduction("2 PM", 8.5),
            HourlyProduction("4 PM", 6.1),
            HourlyProduction("6 PM", 2.8),
            HourlyProduction("8 PM", 0.4),
            HourlyProduction("10 PM", 0.0),
            HourlyProduction("12 AM", 0.0)
        )
        return DashboardData(system, weekly, hourly)
    }
}
