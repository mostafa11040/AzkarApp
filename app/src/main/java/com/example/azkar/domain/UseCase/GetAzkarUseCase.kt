package com.example.azkar.domain.UseCase

import com.example.azkar.domain.repo.AzkarRepository
import com.example.azkarapp.domain.model.Azkar

class GetAzkarUseCase(val repo : AzkarRepository) {
    suspend operator fun invoke() : List<Azkar>{
        return repo.getAzkar()
    }
}


