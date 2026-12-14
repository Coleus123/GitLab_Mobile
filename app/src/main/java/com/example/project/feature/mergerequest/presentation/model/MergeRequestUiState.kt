package com.example.project.feature.mergerequest.presentation.model

import com.example.project.core.presentation.UiAction
import com.example.project.core.presentation.UiState

data class MergeRequestUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val mergeRequest: MergeRequestUiModel? = null,
) : UiState

data class MergeRequestUiModel(
    val id: Long,
    val iid: Long,
    val title: String,
    val projectId: Long,
    val description: String?,
    val state: String,
    val createdAt: String,
    val updatedAt: String,
    val mergedAt: String?,
    val closedAt: String?,
    val targetBranch: String,
    val sourceBranch: String,
    val author: UserUiModel,
    val assignees: List<UserUiModel>,
    val reviewers: List<UserUiModel>,
    val labels: List<String>,
    val webUrl: String,
    val isDraft: Boolean,
    val mergeStatus: String?,
    val detailedMergeStatus: String?,
    val hasConflicts: Boolean?,
    val userNotesCount: Int,
    val upvotes: Int,
    val downvotes: Int,
)

data class UserUiModel(
    val id: Long,
    val username: String,
    val name: String,
    val avatarUrl: String?,
)

sealed interface MergeRequestUiAction : UiAction {
    data class LoadMergeRequest(
        val projectId: Long,
        val mergeRequestIid: Long,
    ) : MergeRequestUiAction
}

