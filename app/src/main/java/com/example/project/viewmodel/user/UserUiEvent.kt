package com.example.project.viewmodel.user

sealed interface UserUiEvent {
    data class Error(val message: String) : UserUiEvent
}
