package com.example.azkar.domain.UseCase

import com.example.azkar.domain.model.moaqet.moaqet
import com.example.azkar.domain.repo.SalahRepository

class GetSalahUseCase(private val repo: SalahRepository) {
    // Invokes the repository function
    suspend operator fun invoke(): moaqet? {
        return repo.getSalah()
    }
}
