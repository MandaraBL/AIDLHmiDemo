package com.mandara.hmidemo.di

import com.mandara.hmidemo.data.DataClientRepositoryImpl
import com.mandara.hmidemo.domain.DataClientUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext

    @Module
    @InstallIn(SingletonComponent::class)
    class AppModule {
        @Provides
        fun provideDataRepository(
            @ApplicationContext context: Context
        ): DataClientUseCase {
            return DataClientRepositoryImpl(context)
        }
    }