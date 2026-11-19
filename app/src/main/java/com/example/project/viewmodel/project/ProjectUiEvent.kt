package com.example.project.viewmodel.project

sealed interface ProjectUiEvent {
    data class Error(val message: String) : ProjectUiEvent
}
