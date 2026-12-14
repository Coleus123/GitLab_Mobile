package com.example.project.feature.user.presentation.model

object UserReducer {

    fun UserUiState.loading() = copy(
        isLoading = true,
        error = null,
    )

    fun UserUiState.loaded(user: UserUiModel) = copy(
        isLoading = false,
        user = user,
        error = null,
    )

    fun UserUiState.failed(error: String) = copy(
        isLoading = false,
        error = error,
    )
}