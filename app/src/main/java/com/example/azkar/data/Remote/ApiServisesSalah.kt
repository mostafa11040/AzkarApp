package com.example.azkar.data.Remote

import com.example.azkar.domain.model.moaqet.Data
import com.example.azkar.domain.model.moaqet.Timings
import com.example.azkarapp.domain.model.AzkarResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiServisesSalah {

    @GET("timingsByCity/10-03-2026?city=cairo&country=egypt&method=8")
    // Modified to return the root moaqet object instead of just Timings
    suspend fun getSalah(): Response<com.example.azkar.domain.model.moaqet.moaqet>
}