package com.example.project.feature.user.presentation.mapper

import com.example.project.feature.user.domain.entity.UserEntity
import com.example.project.feature.user.presentation.model.UserUiState

fun UserEntity.toUiState(): UserUiState {
    return UserUiState(
        userName = username,
        name = name,
    )
}