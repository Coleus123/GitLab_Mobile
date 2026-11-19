package com.example.project.viewmodel.projects

sealed interface ProjectsUiEvent {
    data class Error(val message: String) : ProjectsUiEvent
}
