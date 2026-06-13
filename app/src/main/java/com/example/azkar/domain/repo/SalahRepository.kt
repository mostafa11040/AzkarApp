package com.example.azkar.domain.repo

import com.example.azkar.domain.model.moaqet.moaqet

interface SalahRepository {
    // Fetches the salah timings
    suspend fun getSalah(): moaqet?
}
