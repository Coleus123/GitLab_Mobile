package com.example.project.core.network

import com.example.project.app.di.AppScope
import retrofit2.Retrofit
import javax.inject.Inject

@AppScope
class ApiProvider @Inject constructor(
    private val retrofitProvider: RetrofitProvider
) {

    private var retrofit: Retrofit? = null

    fun initialize(config: ApiConfig) {
        retrofit = retrofitProvider.provide(config)
    }

    fun <T> createApi(service: Class<T>): T {
        return requireNotNull(retrofit).create(service)
    }

    fun clear() {
        retrofit = null
    }
}