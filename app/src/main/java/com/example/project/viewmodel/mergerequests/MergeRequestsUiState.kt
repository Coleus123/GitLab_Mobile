package com.example.project.viewmodel.mergerequests

import com.example.project.dto.MergeRequestDto

data class MergeRequestsUiState(
    val mergeRequests: List<MergeRequestDto> = emptyList(),
    val isLoading: Boolean = false,
)
