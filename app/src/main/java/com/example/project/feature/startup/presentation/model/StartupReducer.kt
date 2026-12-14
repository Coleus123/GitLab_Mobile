package com.example.project.feature.startup.presentation.model

object StartupReducer {

    fun StartupUiState.navigateToAuth() = copy(
        effect = StartupUiEffect.NavigateToAuth
    )

    fun StartupUiState.navigateToMain() = copy(
        effect = StartupUiEffect.NavigateToMain
    )

    fun StartupUiState.effectHandled() = copy(
        effect = null
    )
}