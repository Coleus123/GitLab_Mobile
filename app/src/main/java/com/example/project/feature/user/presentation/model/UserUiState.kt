package com.example.project.feature.user.presentation.model

import com.example.project.core.UiAction
import com.example.project.core.UiState

data class UserUiState(
    val userName: String = "",
    val name: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
) : UiState

sealed interface UserUiAction : UiAction {
    data class LoadUser(val userId: Long) : UserUiAction
}