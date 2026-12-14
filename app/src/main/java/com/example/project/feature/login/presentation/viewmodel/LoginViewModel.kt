package com.example.project.feature.login.presentation.viewmodel

import android.util.Log
import com.example.project.core.presentation.BaseViewModel
import com.example.project.core.presentation.launch
import com.example.project.feature.login.domain.repository.LoginRepository
import com.example.project.feature.login.presentation.model.LoginUiAction
import com.example.project.feature.login.presentation.model.LoginUiState
import com.example.project.feature.login.presentation.model.LoginUiStateReducer.effectHandled
import com.example.project.feature.login.presentation.model.LoginUiStateReducer.failed
import com.example.project.feature.login.presentation.model.LoginUiStateReducer.loaded
import com.example.project.feature.login.presentation.model.LoginUiStateReducer.loading
import com.example.project.feature.login.presentation.model.LoginUiStateReducer.serverUrlChanged
import com.example.project.feature.login.presentation.model.LoginUiStateReducer.tokenChanged
import javax.inject.Inject

class LoginViewModel @Inject constructor(
    private val repository: LoginRepository
) : BaseViewModel<LoginUiState, LoginUiAction>(LoginUiState()) {
    override fun onAction(action: LoginUiAction) {
        when (action) {
            is LoginUiAction.OnLoginClicked -> onLoginClicked()
            is LoginUiAction.EffectHandled -> effectHandled()
            is LoginUiAction.OnServerUrlChanged -> onServerUrlChanged(action.serverUrl)
            is LoginUiAction.OnTokenChanged -> onTokenChanged(action.token)
        }
    }

    private fun onLoginClicked() {
        launch(
            onError = { throwable ->
                val message = throwable.message ?: "Ошибка логина"
                Log.e(LOG_TAG, message)
                failed(message)
            }
        ) {
            with(state.value.loginUiModel) {
                loading()
                repository.login(serverUrl, token)
                loaded()
            }
        }
    }

    private fun onServerUrlChanged(serverUrl: String){
        updateState { serverUrlChanged(serverUrl) }
    }

    private fun onTokenChanged(token: String){
        updateState { tokenChanged(token) }
    }

    private fun loading() {
        updateState { loading() }
    }

    private fun loaded() {
        updateState { loaded() }
    }

    private fun failed(message: String) {
        updateState { failed(message) }
    }

    fun effectHandled() {
        updateState { effectHandled() }
    }

    companion object {
        private const val LOG_TAG = "LoginViewModel"
    }
}