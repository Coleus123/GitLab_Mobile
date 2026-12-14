package com.example.project.feature.startup.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState

data class StartupUiState(
    val effect: StartupUiEffect? = null
) : UiState

sealed interface StartupUiAction : UiAction{
    data object CheckConfig : StartupUiAction
    data object EffectHandled : StartupUiAction
}

sealed interface StartupUiEffect {
    data object NavigateToAuth : StartupUiEffect
    data object NavigateToMain : StartupUiEffect
}