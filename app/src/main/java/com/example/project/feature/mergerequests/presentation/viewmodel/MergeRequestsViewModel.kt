package com.example.project.feature.mergerequests.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.project.core.launch
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository
import com.example.project.feature.mergerequests.presentation.mapper.toUiModels
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.failed
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.loaded
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.loading
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MergeRequestsViewModel(private val remoteDataSource: MergeRequestsRepository) : ViewModel() {
    private val mutableState = MutableStateFlow(MergeRequestsUiState())
    val state: StateFlow<MergeRequestsUiState> = mutableState.asStateFlow()

    fun loadMergeRequests(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить merge requests"
                Log.e(LOG_TAG, "$errorMessage, Id проекта - $projectId")
                mutableState.update { it.failed(errorMessage) }
            },
        ) {
            mutableState.update { it.loading() }
            val mergeRequests = remoteDataSource.getMergeRequests(projectId).toUiModels()
            mutableState.update { it.loaded(mergeRequests) }
            Log.d(LOG_TAG, "Merge requests загружены Id проекта - $projectId")
        }
    }

    companion object {
        private const val LOG_TAG = "MergeRequestsViewModel"
    }
}