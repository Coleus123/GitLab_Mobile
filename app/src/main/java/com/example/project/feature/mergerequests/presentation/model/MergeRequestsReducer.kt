package com.example.project.feature.mergerequests.presentation.model

object MergeRequestsReducer {

    fun MergeRequestsUiState.loading(projectId: Long?) = copy(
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

    fun MergeRequestsUiState.effectHandled() = copy(effect = null)

    fun MergeRequestsUiState.navigateToMergeRequest(
        projectId: Long,
        mergeRequestIid: Long,
    ) = copy(
        effect = MergeRequestsEffect.NavigateToMergeRequest(
            projectId = projectId,
            mergeRequestIid = mergeRequestIid,
        )
    )
}