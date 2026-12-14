package com.example.project.feature.login.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState

data class LoginUiState(
    val loginUiModel: LoginUiModel = LoginUiModel(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val effect: LoginUiEffect? = null,
) : UiState

data class LoginUiModel(
    val serverUrl: String = "",
    val token: String = "",
)

sealed interface LoginUiAction : UiAction {
    data class OnServerUrlChanged(val serverUrl: String) : LoginUiAction
    data class OnTokenChanged(val token: String) : LoginUiAction
    data object OnLoginClicked : LoginUiAction
    data object EffectHandled : LoginUiAction
}

sealed interface LoginUiEffect {
    data object NavigateToMain : LoginUiEffect
}

private fun LoginUiState.serverUrlChanged(serverUrl: String): LoginUiState =
    copy(loginUiModel = loginUiModel.copy(serverUrl = serverUrl))