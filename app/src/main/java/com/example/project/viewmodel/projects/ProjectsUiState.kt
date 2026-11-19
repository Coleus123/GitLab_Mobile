package com.example.project.viewmodel.projects

import com.example.project.dto.ProjectDto

data class ProjectsUiState(
    val projects: List<ProjectDto> = emptyList(),
    val isLoading: Boolean = false,
)
