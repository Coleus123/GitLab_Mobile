package com.example.project.feature.projects.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState

data class ProjectsUiState(
    val projects: List<ProjectUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val effect: ProjectsUiEffect? = null
) : UiState

sealed interface ProjectsUiAction : UiAction {
    object LoadProjects : ProjectsUiAction
    data class OnProjectClicked(val id: Long) : ProjectsUiAction
    object EffectHandled : ProjectsUiAction
}

sealed interface ProjectsUiEffect {
    data class NavigateToProject(val projectId: Long) : ProjectsUiEffect
}