package com.example.project.feature.login.data.datasource.remote

import retrofit2.Response
import retrofit2.http.GET

interface LoginApi {
    @GET("user")
    suspend fun getUser(): Response<Unit>
}