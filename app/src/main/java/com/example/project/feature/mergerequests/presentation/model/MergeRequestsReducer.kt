package com.example.project.feature.mergerequests.presentation.model

object MergeRequestsReducer {

    fun MergeRequestsUiState.loading() = copy(
        isLoading = true,
    )

    fun MergeRequestsUiState.loaded(mergeRequests: List<MergeRequestUiModel>) = copy(
        isLoading = false,
        mergeRequests = mergeRequests,
    )

    fun MergeRequestsUiState.failed(errorMessage: String) = copy(
        isLoading = false,
        error = errorMessage,
    )
}