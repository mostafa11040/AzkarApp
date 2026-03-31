    package com.example.azkar.domain.repo

    import com.example.azkarapp.domain.model.Azkar


    interface AzkarRepository{

        suspend fun getAzkar() : List<Azkar>
    }