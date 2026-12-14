package com.example.project.feature.mergerequests.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState


data class MergeRequestsUiState(
    val mergeRequests: List<MergeRequestUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val effect: MergeRequestsEffect? = null,
) : UiState

sealed interface MergeRequestsUiAction : UiAction {
    data class LoadMergeRequests(val projectId : Long?) : MergeRequestsUiAction
    data class OnMergeRequestClicked(
        val projectId: Long,
        val mergeRequestIid: Long,
    ) : MergeRequestsUiAction
    data object EffectHandled : MergeRequestsUiAction
}

sealed interface MergeRequestsEffect{
    data class NavigateToMergeRequest(
        val projectId: Long,
        val mergeRequestIid: Long,
    ) : MergeRequestsEffect
}