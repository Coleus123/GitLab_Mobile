package com.example.project.feature.mergerequest.data.model.remote


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MergeRequestDto(
    val id: Long,
    val iid: Long,
    @SerialName("project_id")
    val projectId: Long,
    val title: String,
    val description: String? = null,
    val state: String,
    @SerialName("created_at") val createdAt: String,
    @SerialName("updated_at") val updatedAt: String,
    @SerialName("merged_at") val mergedAt: String? = null,
    @SerialName("closed_at") val closedAt: String? = null,
    @SerialName("target_branch") val targetBranch: String,
    @SerialName("source_branch") val sourceBranch: String,
    val author: UserDto,
    val assignees: List<UserDto> = emptyList(),
    val reviewers: List<UserDto> = emptyList(),
    val labels: List<String> = emptyList(),
    @SerialName("web_url") val webUrl: String,
    val draft: Boolean = false,
    @SerialName("work_in_progress") val workInProgress: Boolean = false,
    @SerialName("merge_status") val mergeStatus: String? = null,
    @SerialName("detailed_merge_status") val detailedMergeStatus: String? = null,
    @SerialName("has_conflicts") val hasConflicts: Boolean? = null,
    @SerialName("user_notes_count") val userNotesCount: Int = 0,
    val upvotes: Int = 0,
    val downvotes: Int = 0,
    @SerialName("should_remove_source_branch") val shouldRemoveSourceBranch: Boolean? = null,
    val squash: Boolean? = null
)