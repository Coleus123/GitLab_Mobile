package com.example.project.feature.mergerequests.presentation.viewmodel

import android.util.Log
import com.example.project.core.presentation.BaseViewModel
import com.example.project.core.presentation.launch
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository
import com.example.project.feature.mergerequests.presentation.mapper.toUiModels
import com.example.project.feature.mergerequests.presentation.model.MergeRequestUiModel
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.effectHandled
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.failed
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.loaded
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.loading
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsReducer.navigateToMergeRequest
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiAction
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiState
import javax.inject.Inject

class MergeRequestsViewModel @Inject constructor(
    private val repository: MergeRequestsRepository,
) : BaseViewModel<MergeRequestsUiState, MergeRequestsUiAction>(MergeRequestsUiState()) {

    override fun onAction(action: MergeRequestsUiAction) {
        when (action) {
            MergeRequestsUiAction.EffectHandled -> effectHandled()
            is MergeRequestsUiAction.LoadMergeRequests -> loadMergeRequests(action.projectId)
            is MergeRequestsUiAction.OnMergeRequestClicked ->
                onMergeRequestClicked(action.projectId, action.mergeRequestIid)
        }
    }

    private fun loadMergeRequests(projectId: Long?) {
        if (state.value.isLoading || state.value.mergeRequests.isNotEmpty()) {
            return
        }
        launch(
            onError = { throwable ->
                val message = "Не удалось загрузить merge requests"
                Log.e(LOG_TAG, "$message, projectId: $projectId", throwable)
                failed(message)
            },
        ) {
            loading(projectId)
            val mergeRequests = repository.getMergeRequests(projectId).toUiModels()
            loaded(mergeRequests)
        }
    }

    private fun onMergeRequestClicked(projectId: Long, mergeRequestIid: Long) {
        updateState { navigateToMergeRequest(projectId, mergeRequestIid) }
    }

    private fun failed(message: String) = updateState { failed(message) }
    private fun loading(projectId: Long?) = updateState { loading(projectId) }
    private fun loaded(list: List<MergeRequestUiModel>) = updateState { loaded(list) }
    private fun effectHandled() = updateState { effectHandled() }

    companion object {
        private const val LOG_TAG = "MergeRequestsViewModel"
    }
}