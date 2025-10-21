package com.mandara.hmidemo.domain

import kotlinx.coroutines.flow.StateFlow

interface DataClientUseCase {
    fun bindService()
    fun unbindService()
    fun updateData(value: Boolean)
    fun getData(): StateFlow<Boolean>
}