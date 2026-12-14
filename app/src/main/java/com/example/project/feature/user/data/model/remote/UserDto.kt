package com.example.project.feature.user.data.model.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Long,
    val username: String,
    val name: String,
    @SerialName("avatar_url") val avatarUrl: String?,
    val bio: String? = null,
    val location: String? = null,
    val organization: String? = null,
    @SerialName("job_title") val jobTitle: String? = null,
    @SerialName("website_url") val websiteUrl: String? = null,
    val github: String? = null,
    val linkedin: String? = null,
    val followers: Int = 0,
    val following: Int = 0,
    @SerialName("created_at") val createdAt: String? = null,
    @SerialName("last_activity_on") val lastActivityOn: String? = null
)