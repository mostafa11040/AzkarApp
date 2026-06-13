package com.example.azkar.presintaion

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.azkar.data.Remote.RetrofitOblectSalah
import com.example.azkar.data.SalahRepoImpl
import com.example.azkar.domain.UseCase.GetSalahUseCase
import com.example.azkar.domain.model.moaqet.moaqet
import kotlinx.coroutines.launch

class SalahViewModel : ViewModel() {

    // Instantiate UseCase with Repo and Retrofit Object
    private val useCase = GetSalahUseCase(SalahRepoImpl(RetrofitOblectSalah.api))

    // MutableLiveData for moaqet
    private val _salahTimings = MutableLiveData<moaqet?>()
    val salahTimings: LiveData<moaqet?> = _salahTimings

    init {
        // Fetch timings on ViewModel initialization
        fetchSalahTimings()
    }

    // Function to launch coroutine and fetch data
    private fun fetchSalahTimings() {
        viewModelScope.launch {
            try {
                val result = useCase()
                _salahTimings.value = result // Update livedata with fetched result
            } catch (e: Exception) {
                e.printStackTrace()
                _salahTimings.value = null // In case of failure, set as null
            }
        }
    }
}
