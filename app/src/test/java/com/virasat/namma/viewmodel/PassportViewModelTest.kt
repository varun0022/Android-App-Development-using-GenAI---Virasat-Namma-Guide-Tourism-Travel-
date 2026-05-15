package com.virasat.namma.viewmodel

import com.virasat.namma.data.repository.PassportRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PassportViewModelTest {

    private lateinit var viewModel: PassportViewModel
    private val repository: PassportRepository = mockk(relaxed = true)
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = PassportViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `checkIn saves visit when site not already visited`() {
        // Given
        val siteId = "SITE_123"
        val siteName = "Great Temple"
        coEvery { repository.isAlreadyVisited(siteId) } returns false

        // When
        viewModel.checkIn(siteId, siteName)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        coVerify { repository.saveVisit(siteId, siteName, any()) }
    }

    @Test
    fun `checkIn does not save visit when site already visited`() {
        // Given
        val siteId = "SITE_123"
        val siteName = "Great Temple"
        coEvery { repository.isAlreadyVisited(siteId) } returns true

        // When
        viewModel.checkIn(siteId, siteName)
        testDispatcher.scheduler.advanceUntilIdle()

        // Then
        coVerify(exactly = 0) { repository.saveVisit(siteId, siteName, any()) }
    }
}
