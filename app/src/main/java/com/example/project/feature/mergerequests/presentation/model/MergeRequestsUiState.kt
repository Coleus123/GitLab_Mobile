package com.example.project.feature.mergerequests.presentation.model


data class MergeRequestsUiState(
    val mergeRequests: List<MergeRequestUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)