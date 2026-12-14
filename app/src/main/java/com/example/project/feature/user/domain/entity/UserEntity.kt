package com.example.project.feature.user.domain.entity

import com.example.project.core.domain.Entity

data class UserEntity(
    val id: Long,
    val username: String,
    val name: String,
    val avatarUrl: String?,
    val bio: String?,
    val location: String?,
    val organization: String?,
    val jobTitle: String?,
    val websiteUrl: String?,
    val github: String?,
    val linkedin: String?,
    val followers: Int,
    val following: Int,
    val createdAt: String?,
    val lastActivityOn: String?
) : Entity