package com.example.project.feature.user.presentation.mapper

import com.example.project.feature.user.domain.entity.UserEntity
import com.example.project.feature.user.presentation.model.UserUiModel

fun UserEntity.toUiModel(): UserUiModel {
    return UserUiModel(
        id = id,
        userName = username,
        name = name,
        avatarUrl = avatarUrl,
        bio = bio,
        location = location,
        organization = organization,
        jobTitle = jobTitle,
        websiteUrl = websiteUrl,
        github = github,
        linkedin = linkedin,
        followers = followers,
        following = following,
        createdAt = createdAt?.substringBefore("T"),
        lastActivityOn = lastActivityOn
    )
}