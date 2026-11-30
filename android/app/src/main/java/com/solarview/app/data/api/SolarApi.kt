package com.solarview.app.data.api

import com.solarview.app.data.model.ApiResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface SolarApi {
    @GET("api/dashboard")
    suspend fun getDashboard(): ApiResponse

    @GET("api/systems/{id}")
    suspend fun getSystem(@Path("id") id: String): ApiResponse
}
