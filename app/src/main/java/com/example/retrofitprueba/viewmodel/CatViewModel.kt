package com.example.retrofitprueba.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitprueba.data.network.RetrofitInstance
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CatViewModel : ViewModel() {
    private val _catUrl = MutableStateFlow("")
    val catUrl = _catUrl.asStateFlow()

    fun fetchCat() {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api.getRandomCat()
                _catUrl.value = response.firstOrNull()?.url ?: ""
            } catch (e: Exception) {
                e.printStackTrace() // muestra en Logcat
                _catUrl.value = "" // evita crash
            }
        }
    }
}
