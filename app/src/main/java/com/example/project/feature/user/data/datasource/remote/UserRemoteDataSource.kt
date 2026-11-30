package com.example.project.feature.user.data.datasource.remote

import com.example.project.feature.user.data.model.UserDto

interface UserRemoteDataSource {
    suspend fun getUser(id: Long): UserDto
}