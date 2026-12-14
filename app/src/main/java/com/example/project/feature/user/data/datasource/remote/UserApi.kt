package com.example.project.feature.user.data.datasource.remote

import com.example.project.feature.user.data.model.remote.UserDto
import retrofit2.http.GET


interface UserApi {
    @GET("user")
    suspend fun getCurrentUser(): UserDto
}