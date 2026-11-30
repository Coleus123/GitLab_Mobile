package com.example.project.feature.projects.presentation.model

object ProjectsReducer {

    fun ProjectsUiState.loading() =
        copy(isLoading = true, error = null)

    fun ProjectsUiState.loaded(projects: List<ProjectUiModel>) =
        copy(isLoading = false, projects = projects, error = null)

    fun ProjectsUiState.failed(error: String) =
        copy(isLoading = false, error = error)

    fun ProjectsUiState.navigateToProject(projectId: Long) =
        copy(effect = ProjectsUiEffect.NavigateToProject(projectId))

    fun ProjectsUiState.effectHandled() = copy(effect = null)
}