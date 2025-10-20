package com.example.s4648132assignment2.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.s4648132assignment2.data.ApiService
import com.example.s4648132assignment2.data.Entity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel() {

    var entities by mutableStateOf<List<Entity>>(emptyList())
    var errorMessage by mutableStateOf<String?>(null)
    var isLoading by mutableStateOf(false)

    fun loadData(keypass: String) {
        if (keypass.isBlank()) {
            errorMessage = "Keypass is missing. Cannot load data."
            return
        }
        getDashboardData(keypass)
    }

    private fun getDashboardData(keypass: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = apiService.getDashboardData(keypass)
                entities = response.entities
            } catch (e: Exception) {
                errorMessage = e.message ?: "An unknown error occurred."
            } finally {
                isLoading = false
            }
        }
    }
}