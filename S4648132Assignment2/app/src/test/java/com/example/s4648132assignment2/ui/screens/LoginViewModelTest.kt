package com.example.s4648132assignment2.ui.screens

import com.example.s4648132assignment2.data.ApiService
import com.example.s4648132assignment2.data.LoginRequest
import com.example.s4648132assignment2.data.LoginResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class LoginViewModelTest {

    private lateinit var viewModel: LoginViewModel
    private lateinit var apiService: ApiService
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        apiService = Mockito.mock(ApiService::class.java)
        viewModel = LoginViewModel(apiService)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `login success`() = runTest {
        // Given
        val username = "Alisha"
        val password = "4648132"
        val expectedKeypass = "test_keypass"
        val loginResponse = LoginResponse(expectedKeypass)

        whenever(apiService.login(any(), any())).thenReturn(loginResponse)

        viewModel.onUsernameChange(username)
        viewModel.onPasswordChange(password)

        // When
        var resultKeypass: String? = null
        viewModel.login(onLoginSuccess = { resultKeypass = it })
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertNull(viewModel.errorMessage)
        assertEquals(expectedKeypass, resultKeypass)
    }

    @Test
    fun `login failure`() = runTest {
        // Given
        val username = "Alisha"
        val password = "wrong_password"
        val expectedErrorMessage = "HTTP 401 Unauthorized"

        whenever(apiService.login(any(), any())).thenThrow(RuntimeException(expectedErrorMessage))

        viewModel.onUsernameChange(username)
        viewModel.onPasswordChange(password)

        // When
        var resultKeypass: String? = null
        viewModel.login(onLoginSuccess = { resultKeypass = it })
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertNull(resultKeypass)
        assertEquals(expectedErrorMessage, viewModel.errorMessage)
    }
}