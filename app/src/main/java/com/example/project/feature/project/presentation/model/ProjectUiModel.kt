package com.example.project.feature.project.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState


data class ProjectUiState(
    val name: String = "",
    val pathWithNamespace: String = "",
    val description: String? = null,
    val visibility: String? = null,
    val starCount: Int = 0,
    val lastActivityAt: String? = null,
    val statistics: ProjectStatisticsUiModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val effect: ProjectUiEffect? = null,
) : UiState

data class ProjectStatisticsUiModel(
    val commitCount: Int = 0,
)

sealed interface ProjectUiAction : UiAction {
    data class LoadProject(val projectId : Long) : ProjectUiAction
    data object OnMergeRequestsClicked : ProjectUiAction
    data object EffectHandled : ProjectUiAction
}

sealed interface ProjectUiEffect {
    data object NavigateToMergeRequests : ProjectUiEffect
}