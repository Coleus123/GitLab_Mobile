package com.example.project.core.network

import com.example.project.app.di.AppScope
import dagger.Module
import dagger.Provides
import kotlinx.serialization.json.Json

@Module
object NetworkProvidesModule {

    @Provides
    @AppScope
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
    }
}