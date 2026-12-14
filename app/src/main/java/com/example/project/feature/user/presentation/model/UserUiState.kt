package com.example.project.feature.user.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState

data class UserUiState(
    val user: UserUiModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
) : UiState

sealed interface UserUiAction : UiAction {
    data object LoadUser : UserUiAction
}