package com.example.project.feature.user.presentation.model

data class UserUiModel(
    val id: Long,
    val userName: String,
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
)