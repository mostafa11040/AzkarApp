package com.example.azkar.presintaion

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.azkar.data.AzkarRepoImpl
import com.example.azkar.data.Remote.RetrofitObject
import com.example.azkar.domain.UseCase.GetAzkarUseCase
import com.example.azkarapp.domain.model.Azkar
import kotlinx.coroutines.launch


class AzkarViewModel : ViewModel() {

    val useCase = GetAzkarUseCase(AzkarRepoImpl(RetrofitObject.api))

    private val _azkar = MutableLiveData<List<Azkar>>(emptyList())
    val azkar: LiveData<List<Azkar>> = _azkar

    init {
        fetchAzkar()
    }


    fun fetchAzkar(){
        viewModelScope.launch {
            try {
                val result = useCase()
                _azkar.value = result
            } catch (e: Exception) {
                e.printStackTrace()
                _azkar.value = emptyList()
            }
        }

        }
    }

