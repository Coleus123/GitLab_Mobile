package com.example.project.feature.user.presentation.viewmodel

import android.util.Log
import com.example.project.core.BaseViewModel
import com.example.project.core.launch
import com.example.project.feature.user.domain.repository.UserRepository
import com.example.project.feature.user.presentation.mapper.toUiState
import com.example.project.feature.user.presentation.model.UserReducer.failed
import com.example.project.feature.user.presentation.model.UserReducer.loaded
import com.example.project.feature.user.presentation.model.UserReducer.loading
import com.example.project.feature.user.presentation.model.UserUiAction
import com.example.project.feature.user.presentation.model.UserUiState

class UserViewModel(private val repository: UserRepository)
    : BaseViewModel<UserUiState, UserUiAction>(UserUiState()) {

    override fun onAction(action: UserUiAction) {
        when (action) {
            is UserUiAction.LoadUser -> loadUser(action.userId)
        }
    }

    private fun loadUser(userId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить пользователя"
                Log.e(LOG_TAG, "$errorMessage $userId")
                failed(errorMessage)
            },
        ) {
            loading()
            val uiState = repository.getUser(userId).toUiState()
            loaded(uiState)
            Log.d(LOG_TAG, "Пользователь $userId загружен")
        }
    }

    private fun failed(errorMessage: String) = updateState { failed(errorMessage) }
    private fun loaded(state : UserUiState) = updateState { loaded(state) }
    private fun loading() = updateState { loading() }
    companion object {
        private const val LOG_TAG = "UserViewModel"
    }
}