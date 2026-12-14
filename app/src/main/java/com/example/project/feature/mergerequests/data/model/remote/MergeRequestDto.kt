package com.example.project.feature.mergerequests.data.model.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MergeRequestDto(
    val id: Long,
    val iid: Long,
    @SerialName("project_id") val projectId: Long,
    val title: String,
    val state: String,
    @SerialName("source_branch") val sourceBranch: String,
    @SerialName("target_branch") val targetBranch: String,
)