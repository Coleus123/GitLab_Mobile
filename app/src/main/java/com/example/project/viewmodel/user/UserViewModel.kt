package com.example.project.viewmodel.user

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.project.remoteDataSource.FakeRemoteDataSource
import com.example.project.remoteDataSource.RemoteDataSource
import com.example.project.viewmodel.tools.launch
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class UserViewModel : ViewModel() {
    private val remoteDataSource: RemoteDataSource = FakeRemoteDataSource()
    private val mutableState = MutableStateFlow(UserUiState())
    val state: StateFlow<UserUiState> = mutableState.asStateFlow()
    private val mutableEvents = MutableSharedFlow<UserUiEvent>()
    val events: SharedFlow<UserUiEvent> = mutableEvents.asSharedFlow()

    fun loadUser(userId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить пользователя $userId"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(UserUiEvent.Error(errorMessage))
            },
            blockFinally = {
                mutableState.update { it.copy(isLoading = false) }
            },
        ) {
            mutableState.update { it.copy(isLoading = true) }
            val user = remoteDataSource.getUser(userId)
            mutableState.update { it.copy(user = user) }
            Log.d(LOG_TAG, "Пользователь $userId загружен")
        }
    }

    companion object {
        private const val LOG_TAG = "UserViewModel"
    }
}
