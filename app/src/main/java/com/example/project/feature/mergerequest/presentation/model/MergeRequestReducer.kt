package com.example.project.feature.mergerequest.presentation.model

object MergeRequestReducer {
    fun MergeRequestUiState.loading() = copy(isLoading = true, error = null)
    fun MergeRequestUiState.loaded(mereRequestUiModel: MergeRequestUiModel) =
        copy(mergeRequest = mereRequestUiModel, isLoading = false, error = null)
    fun MergeRequestUiState.failed(error: String) =
        copy(error = error, isLoading = false)

}