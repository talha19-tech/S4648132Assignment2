package com.example.s4648132assignment2.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.s4648132assignment2.data.ApiService
import com.example.s4648132assignment2.data.LoginRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import retrofit2.HttpException
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel() {

    var username by mutableStateOf("Alisha")
    var password by mutableStateOf("4648132")
    var errorMessage by mutableStateOf<String?>(null)
    var isLoading by mutableStateOf(false)

    fun onUsernameChange(username: String) {
        this.username = username
    }

    fun onPasswordChange(password: String) {
        this.password = password
    }

    fun login(onLoginSuccess: (String) -> Unit) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            var isLoggedIn = false

            for (location in LOCATIONS) {
                try {
                    val response = apiService.login(
                        location = location,
                        request = LoginRequest(username, password)
                    )
                    onLoginSuccess(response.keypass)
                    isLoggedIn = true
                    break // Exit loop on successful login
                } catch (e: HttpException) {
                    if (e.code() == 404) {
                        // Location not found, try the next one
                        println("Login failed for location $location: ${e.message()}")
                    } else {
                        errorMessage = e.message() ?: "An unexpected HTTP error occurred."
                        isLoggedIn = false
                        break
                    }
                } catch (e: Exception) {
                    errorMessage = e.message ?: "An unexpected error occurred."
                    isLoggedIn = false
                    break
                }
            }

            if (!isLoggedIn && errorMessage == null) {
                errorMessage = "All API locations failed. Please verify the API endpoints."
            }

            isLoading = false
        }
    }

    companion object {
        // As confirmed, "sydney" is the correct location.
        // If this changes, update it here.
        private val LOCATIONS = listOf("sydney", "footscray", "br")
    }
}