package com.example.project.viewmodel.projecttools

sealed interface ProjectToolsUiEvent {
    data class Error(val message: String) : ProjectToolsUiEvent
}
