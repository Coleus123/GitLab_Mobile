package com.example.project.viewmodel.user.model

import com.example.project.dto.UserDto

object UserReducer {

    fun UserUiState.loading() = copy(
        isLoading = true,
        error = null,
    )

    fun UserUiState.loaded(user: UserDto) = copy(
        isLoading = false,
        userName = user.username,
        name = user.name,
        error = null,
    )

    fun UserUiState.failed(error: String) = copy(
        isLoading = false,
        userName = "",
        name = "",
        error = error,
    )
}