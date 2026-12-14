package com.example.project.core.network

import okhttp3.Interceptor
import okhttp3.Response

class ApiKeyInterceptor(private val token: String) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val newRequest = original.newBuilder()
            .header("PRIVATE-TOKEN", token)
            .build()
        return chain.proceed(newRequest)
    }
}