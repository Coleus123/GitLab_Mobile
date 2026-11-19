package com.example.project.viewmodel.user

import com.example.project.dto.UserDto

data class UserUiState(
    val user: UserDto? = null,
    val isLoading: Boolean = false,
)
