package com.example.project.viewmodel.user.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project.remoteDataSource.RemoteDataSource
import com.example.project.viewmodel.tools.launch
import com.example.project.viewmodel.user.model.UserReducer.failed
import com.example.project.viewmodel.user.model.UserReducer.loaded
import com.example.project.viewmodel.user.model.UserReducer.loading
import com.example.project.viewmodel.user.model.UserUiAction
import com.example.project.viewmodel.user.model.UserUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class UserViewModel(private val remoteDataSource: RemoteDataSource) : ViewModel() {
    private val mutableState = MutableStateFlow(UserUiState())
    val state: StateFlow<UserUiState> = mutableState.asStateFlow()

    fun onAction(action: UserUiAction) {
        when (action) {
            is UserUiAction.LoadUser -> loadUser(action.userId)
        }
    }

    private fun loadUser(userId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить пользователя"
                Log.e(LOG_TAG, "$errorMessage $userId")
                mutableState.update { it.failed(errorMessage) }
            },
        ) {
            mutableState.update { it.loading() }
            val user = remoteDataSource.getUser(userId)
            mutableState.update { it.loaded(user) }
            Log.d(LOG_TAG, "Пользователь $userId загружен")
        }
    }

    companion object {
        private const val LOG_TAG = "UserViewModel"
    }
}

@Suppress("UNCHECKED_CAST")
class UserViewModelFactory(
    private val remoteDataSource: RemoteDataSource
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        assert(modelClass == UserViewModel::class.java)
        return UserViewModel(remoteDataSource) as T
    }
}