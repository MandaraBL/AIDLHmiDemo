package com.mandara.hmidemo

import com.mandara.hmidemo.domain.DataClientUseCase
import com.mandara.hmidemo.presentation.DataClientViewModel
import io.mockk.every
import io.mockk.mockk
import io.mockk.unmockkAll
import io.mockk.verify
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class DataClientViewModelTest {

    private lateinit var mockUseCase: DataClientUseCase
    private lateinit var viewModel: DataClientViewModel

    private val mockFlow = MutableStateFlow(false)

    @Before
    fun setup() {
        mockUseCase = mockk(relaxed = true)
        every { mockUseCase.getData() } returns mockFlow

        viewModel = DataClientViewModel(mockUseCase)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun `data should expose state from usecase`() = runTest {
        mockFlow.value = true
        assertEquals(true, viewModel.data.value)

        mockFlow.value = false
        assertEquals(false, viewModel.data.value)
    }

    @Test
    fun `init should call bindService`() {
        viewModel.init()
        verify { mockUseCase.bindService() }
    }

    @Test
    fun `updateData should call updateData in usecase`() {
        viewModel.updateData(true)
        verify { mockUseCase.updateData(true) }
    }

    @Test
    fun `unbindService should call unbindService in usecase`() {
        viewModel.unbindService()
        verify { mockUseCase.unbindService() }
    }
}
