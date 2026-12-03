package com.example.project.feature.mergerequests.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MergeRequestDto(
    val id: Long,
    val iid: Long,
    val title: String,
    val state: String,
    @SerialName("source_branch")val sourceBranch: String,
    @SerialName("target_branch")val targetBranch: String,
)