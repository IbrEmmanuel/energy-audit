package com.solarview.app.data.model

data class SolarSystem(
    val id: String,
    val name: String,
    val deviceCount: Int,
    val currentPowerKw: Double,
    val maxPowerKw: Double,
    val changeVsYesterdayPercent: Double,
    val weather: String,
    val imageUrl: String
)

data class DailyProduction(
    val day: String,
    val powerKw: Double,
    val isToday: Boolean = false
)

data class HourlyProduction(
    val hourLabel: String,
    val powerKw: Double
)

data class DashboardData(
    val system: SolarSystem,
    val weekly: List<DailyProduction>,
    val hourly: List<HourlyProduction>
)

data class ApiResponse(
    val system: SolarSystem,
    val weekly: List<DailyProduction>,
    val hourly: List<HourlyProduction>
)
