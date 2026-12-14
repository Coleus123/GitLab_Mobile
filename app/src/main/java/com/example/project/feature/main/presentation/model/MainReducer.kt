package com.example.project.feature.main.presentation.model

object MainReducer {
    fun MainUiState.navigateToProjects() =
        copy(effect = MainUiEffect.NavigateToProjects)
    fun MainUiState.navigateToProfile() =
        copy(effect = MainUiEffect.NavigateToProfile)
    fun MainUiState.effectHandled() =
        copy(effect = null)
    fun MainUiState.navigateToMergeRequests() = copy(effect = MainUiEffect.NavigateToMergeRequests)
}