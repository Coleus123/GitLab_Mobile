package com.example.project.feature.main.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState

data class MainUiState(
    val effect : MainUiEffect? = null
) : UiState

sealed interface MainUiAction : UiAction {
    data object EffectHandled : MainUiAction
    data object OnProjectsClicked : MainUiAction
    data object OnProfileClicked : MainUiAction
    data object OnMergeRequestsClicked : MainUiAction
}

sealed interface MainUiEffect {
    data object NavigateToMergeRequests : MainUiEffect
    data object NavigateToProjects : MainUiEffect
    data object NavigateToProfile : MainUiEffect
}