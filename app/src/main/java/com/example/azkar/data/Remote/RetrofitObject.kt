package com.example.azkar.data.Remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



object RetrofitObject {
    const val BASE_URL= "https://ahegazy.github.io/muslimKit/json/"
    val api: ApiServises by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiServises::class.java)

    }
}