package com.example.project.feature.user.data.datasource.remote

import com.example.project.feature.user.data.model.remote.UserDto

interface UserRemoteDataSource {
    suspend fun getUser(): UserDto
}