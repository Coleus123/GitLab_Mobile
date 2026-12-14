package com.example.project.feature.user.data.mapper

import com.example.project.feature.user.data.model.local.UserDbModel
import com.example.project.feature.user.data.model.remote.UserDto
import com.example.project.feature.user.domain.entity.UserEntity

fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        username = username,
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
        createdAt = createdAt,
        lastActivityOn = lastActivityOn,
    )
}

fun UserEntity.toDbModel(): UserDbModel {
    return UserDbModel(
        id = id,
        username = username,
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
        createdAt = createdAt,
        lastActivityOn = lastActivityOn,
    )
}

fun UserDbModel.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        username = username,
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
        createdAt = createdAt,
        lastActivityOn = lastActivityOn,
    )
}