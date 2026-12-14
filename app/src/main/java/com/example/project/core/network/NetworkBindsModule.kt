package com.example.project.core.network

import com.example.project.app.di.AppScope
import dagger.Binds
import dagger.Module

@Module
interface NetworkBindsModule {

    @Binds
    @AppScope
    fun bindApiConfigRepository(
        impl: ApiConfigRepositoryImpl
    ): ApiConfigRepository
}