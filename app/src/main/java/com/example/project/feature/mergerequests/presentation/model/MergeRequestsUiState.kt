package com.example.project.feature.mergerequests.presentation.model

import com.example.project.core.UiAction
import com.example.project.core.UiState


data class MergeRequestsUiState(
    val mergeRequests: List<MergeRequestUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val effect: MergeRequestsEffect? = null,
) : UiState

sealed interface MergeRequestsUiAction : UiAction {
    object NavigateToMergeRequest : MergeRequestsUiAction
}

sealed interface MergeRequestsEffect{
    data object NavigateToMergeRequest : MergeRequestsEffect
}