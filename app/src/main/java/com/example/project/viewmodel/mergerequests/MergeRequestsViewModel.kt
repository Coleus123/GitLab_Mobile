package com.example.project.viewmodel.mergerequests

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

class MergeRequestsViewModel : ViewModel() {
    private val remoteDataSource: RemoteDataSource = FakeRemoteDataSource()
    private val mutableState = MutableStateFlow(MergeRequestsUiState())
    val state: StateFlow<MergeRequestsUiState> = mutableState.asStateFlow()
    private val mutableEvents = MutableSharedFlow<MergeRequestsUiEvent>()
    val events: SharedFlow<MergeRequestsUiEvent> = mutableEvents.asSharedFlow()

    fun loadMergeRequests(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить merge requests, Id проекта - $projectId"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(MergeRequestsUiEvent.Error(errorMessage))
            },
            blockFinally = {
                mutableState.update { it.copy(isLoading = false) }
            },
        ) {
            mutableState.update { it.copy(isLoading = true) }
            val mergeRequests = remoteDataSource.getMergeRequests(projectId)
            mutableState.update { it.copy(mergeRequests = mergeRequests) }
            Log.d(LOG_TAG, "Merge requests загружены Id проекта - $projectId")
        }
    }

    companion object {
        private const val LOG_TAG = "MergeRequestsViewModel"
    }
}
