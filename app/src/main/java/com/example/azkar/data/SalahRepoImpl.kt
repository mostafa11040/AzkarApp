package com.example.azkar.data

import com.example.azkar.data.Remote.ApiServisesSalah
import com.example.azkar.domain.model.moaqet.moaqet
import com.example.azkar.domain.repo.SalahRepository

class SalahRepoImpl(
    private val api: ApiServisesSalah
) : SalahRepository {

    override suspend fun getSalah(): moaqet? {
        return try {
            val response = api.getSalah()
            if (response.isSuccessful) {
                // Return the response body if successful
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            // Return null if there's an exception (e.g. network error)
            null
        }
    }
}
