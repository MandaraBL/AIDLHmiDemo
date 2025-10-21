package com.mandara.hmidemo.presentation

import androidx.lifecycle.ViewModel
import com.mandara.hmidemo.domain.DataClientUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DataClientViewModel @Inject constructor(
    private val dataClientUseCase: DataClientUseCase
): ViewModel() {
    val data = dataClientUseCase.getData()

    fun init() {
        dataClientUseCase.bindService()
    }

    fun updateData(value: Boolean) {
        dataClientUseCase.updateData(value)
    }

    fun unbindService() {
        dataClientUseCase.unbindService()
    }
}

