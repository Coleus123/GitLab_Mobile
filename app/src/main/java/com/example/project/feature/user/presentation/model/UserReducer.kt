package com.example.project.feature.user.presentation.model

object UserReducer {

    fun UserUiState.loading() = copy(
        isLoading = true,
        error = null,
    )

    fun UserUiState.loaded(user: UserUiState) = copy(
        isLoading = false,
        userName = user.userName,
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