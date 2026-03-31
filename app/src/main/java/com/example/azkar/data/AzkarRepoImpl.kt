package com.example.azkar.data

import com.example.azkar.data.Remote.ApiServises
import com.example.azkar.data.Remote.RetrofitObject
import com.example.azkar.domain.repo.AzkarRepository
import com.example.azkarapp.domain.model.Azkar



class AzkarRepoImpl (
    private val api: ApiServises
): AzkarRepository {

    override suspend fun getAzkar(): List<Azkar> {
        return try {
            val response = RetrofitObject.api.getAzkar()
            if (response.isSuccessful) {
                response.body()?.content ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
