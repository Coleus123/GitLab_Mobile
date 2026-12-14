package com.example.project.feature.user.presentation.viewmodel

import android.util.Log
import com.example.project.core.presentation.BaseViewModel
import com.example.project.core.presentation.launch
import com.example.project.feature.user.domain.repository.UserRepository
import com.example.project.feature.user.presentation.mapper.toUiModel
import com.example.project.feature.user.presentation.model.UserReducer.failed
import com.example.project.feature.user.presentation.model.UserReducer.loaded
import com.example.project.feature.user.presentation.model.UserReducer.loading
import com.example.project.feature.user.presentation.model.UserUiAction
import com.example.project.feature.user.presentation.model.UserUiModel
import com.example.project.feature.user.presentation.model.UserUiState

import javax.inject.Inject

class UserViewModel @Inject constructor(private val repository: UserRepository)
    : BaseViewModel<UserUiState, UserUiAction>(UserUiState()) {

    override fun onAction(action: UserUiAction) {
        when (action) {
            is UserUiAction.LoadUser -> loadUser()
        }
    }

    private fun loadUser() {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить пользователя"
                Log.e(LOG_TAG, errorMessage)
                failed(errorMessage)
            }
        ) {
            loading()
            val result = repository.getUser()
            loaded(result.toUiModel())
            Log.d(LOG_TAG, "Пользователь загружен")
        }
    }

    private fun failed(errorMessage: String) = updateState { failed(errorMessage) }
    private fun loaded(user: UserUiModel) = updateState { loaded(user) }
    private fun loading() = updateState { loading() }

    companion object {
        private const val LOG_TAG = "UserViewModel"
    }
}