package com.example.project.feature.user.domain.repository

import com.example.project.feature.user.domain.entity.UserEntity

interface UserRepository {
    suspend fun getUser(id: Long): UserEntity
}