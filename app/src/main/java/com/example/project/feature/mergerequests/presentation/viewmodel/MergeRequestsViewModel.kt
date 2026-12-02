package com.example.project.feature.mergerequests.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.project.core.BaseViewModel
import com.example.project.core.launch
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository
import com.example.project.feature.mergerequests.presentation.mapper.toUiModels
import com.example.project.feature.mergerequests.presentation.model.MergeRequestUiModel
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.failed
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.loaded
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.loading
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiAction
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiState
import kotlinx.coroutines.flow.update

class MergeRequestsViewModel(
    private val remoteDataSource: MergeRequestsRepository
) : BaseViewModel<MergeRequestsUiState, MergeRequestsUiAction>(MergeRequestsUiState()) {

    override fun onAction(action: MergeRequestsUiAction) {
        when(action){
            MergeRequestsUiAction.NavigateToMergeRequest -> {}
        }
    }

    fun loadMergeRequests(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить merge requests"
                Log.e(LOG_TAG, "$errorMessage, Id проекта - $projectId")
                failed(errorMessage)
            },
        ) {
            loading()
            val mergeRequests = remoteDataSource.getMergeRequests(projectId).toUiModels()
            loaded(mergeRequests)
            Log.d(LOG_TAG, "Merge requests загружены Id проекта - $projectId")
        }
    }

    private fun failed(errorMessage: String){
        updateState { failed(errorMessage) }
    }

    private fun loading(){
        updateState { loading() }
    }

    private fun loaded(mergeRequests: List<MergeRequestUiModel>){
        updateState { loaded(mergeRequests) }
    }
    companion object {
        private const val LOG_TAG = "MergeRequestsViewModel"
    }
}