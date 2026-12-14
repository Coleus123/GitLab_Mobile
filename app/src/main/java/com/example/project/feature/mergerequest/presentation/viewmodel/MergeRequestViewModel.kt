package com.example.project.feature.mergerequest.presentation.viewmodel

import android.util.Log
import com.example.project.core.presentation.BaseViewModel
import com.example.project.core.presentation.launch
import com.example.project.feature.mergerequest.domain.repository.MergeRequestRepository
import com.example.project.feature.mergerequest.presentation.mapper.toUiModel
import com.example.project.feature.mergerequest.presentation.model.MergeRequestReducer.failed
import com.example.project.feature.mergerequest.presentation.model.MergeRequestReducer.loaded
import com.example.project.feature.mergerequest.presentation.model.MergeRequestReducer.loading
import com.example.project.feature.mergerequest.presentation.model.MergeRequestUiAction
import com.example.project.feature.mergerequest.presentation.model.MergeRequestUiModel
import com.example.project.feature.mergerequest.presentation.model.MergeRequestUiState
import javax.inject.Inject

class MergeRequestViewModel @Inject constructor(
    val mergeRequestRepository: MergeRequestRepository
) : BaseViewModel<MergeRequestUiState, MergeRequestUiAction>(
    MergeRequestUiState()
) {
    override fun onAction(action: MergeRequestUiAction) {
        when (action) {
            is MergeRequestUiAction.LoadMergeRequest ->
                loadMergeRequest(action.projectId, action.mergeRequestIid)
        }
    }

    private fun loadMergeRequest(projectId: Long, mergeRequestIid: Long){
        if (state.value.isLoading || state.value.mergeRequest != null) {
            return
        }
        launch(
            onError = {
                val message = "Не удалось загрузить merge request"
                Log.e(LOG_TAG, message)
                failed("$message id: $mergeRequestIid")
            }
        ){
            loading()
            val mergeRequest = mergeRequestRepository
                .getMergeRequest(projectId = projectId, mergeRequestIid = mergeRequestIid)
            loaded(mergeRequest.toUiModel())
        }
    }

    private fun loading() = updateState { loading() }
    private fun loaded(mergeRequestUiModel: MergeRequestUiModel) =
        updateState { loaded(mergeRequestUiModel) }
    private fun failed(error: String) = updateState { failed(error) }
    companion object{
        private const val LOG_TAG = "MergeRequestViewModel"
    }
}