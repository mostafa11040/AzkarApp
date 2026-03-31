package com.example.azkar.data.Remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitOblectSalah {

        const val BASE_URL= "https://api.aladhan.com/v1/"
        val api: ApiServisesSalah by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiServisesSalah::class.java)

        }

}