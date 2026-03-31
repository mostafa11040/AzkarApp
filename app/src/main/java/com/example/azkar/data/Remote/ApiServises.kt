package com.example.azkar.data.Remote


import com.example.azkarapp.domain.model.AzkarResponse
import retrofit2.Response
import retrofit2.http.GET


interface ApiServises {
    @GET("azkar_sabah.json")
     suspend fun getAzkar(): Response<AzkarResponse>
}

