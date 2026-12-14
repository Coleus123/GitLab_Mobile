package com.example.project.feature.mergerequest.domain.model

data class UserEntity(
    val id: Long,
    val username: String,
    val name: String,
    val avatarUrl: String?,
)