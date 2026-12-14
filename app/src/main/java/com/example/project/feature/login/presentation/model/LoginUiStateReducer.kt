package com.example.project.feature.login.presentation.model


object LoginUiStateReducer {
    fun LoginUiState.loading() = copy(isLoading = true, error = null)
    fun LoginUiState.loaded() = copy(effect = LoginUiEffect.NavigateToMain)
    fun LoginUiState.failed(message: String) = copy(error = message, isLoading = false)
    fun LoginUiState.effectHandled() = copy(effect = null)
    fun LoginUiState.serverUrlChanged(serverUrl: String) =
        copy(loginUiModel = loginUiModel.copy(serverUrl = serverUrl))

    fun LoginUiState.tokenChanged(token: String) =
        copy(loginUiModel = loginUiModel.copy(token = token))
}