package com.example.s4648132assignment2.ui.screens

import com.example.s4648132assignment2.data.ApiService
import com.example.s4648132assignment2.data.DashboardResponse
import com.example.s4648132assignment2.data.Entity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class DashboardViewModelTest {

    private lateinit var viewModel: DashboardViewModel
    private lateinit var apiService: ApiService
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        apiService = Mockito.mock(ApiService::class.java)
        viewModel = DashboardViewModel(apiService)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadData success`() = runTest {
        // Given
        val keypass = "test_keypass"
        val entities = listOf(Entity("p1", "p2", "desc"))
        val dashboardResponse = DashboardResponse(entities, 1)

        whenever(apiService.getDashboardData(any())).thenReturn(dashboardResponse)

        // When
        viewModel.loadData(keypass)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertNull(viewModel.errorMessage)
        assertEquals(entities, viewModel.entities)
    }

    @Test
    fun `loadData failure`() = runTest {
        // Given
        val keypass = "test_keypass"
        val expectedErrorMessage = "HTTP 500 Internal Server Error"
        whenever(apiService.getDashboardData(any())).thenThrow(RuntimeException(expectedErrorMessage))

        // When
        viewModel.loadData(keypass)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        assertEquals(expectedErrorMessage, viewModel.errorMessage)
        assertEquals(emptyList<Entity>(), viewModel.entities)
    }
}