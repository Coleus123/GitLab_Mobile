package com.example.project.feature.user.data.mapper

import com.example.project.feature.user.data.model.UserDto
import com.example.project.feature.user.data.model.local.UserDbModel
import com.example.project.feature.user.domain.entity.UserEntity

fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        username = username,
        name = name,
        avatarUrl = avatarUrl,
    )
}

fun UserEntity.toDbModel(): UserDbModel {
    return UserDbModel(
        id = id,
        username = username,
        name = name,
        avatarUrl = avatarUrl
    )
}

fun UserDbModel.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        username = username,
        name = name,
        avatarUrl = avatarUrl
    )
}