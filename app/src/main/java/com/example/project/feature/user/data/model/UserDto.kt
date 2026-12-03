package com.example.project.feature.user.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Long,
    val username: String,
    val name: String,
    @SerialName("avatar_url") val avatarUrl: String?
)