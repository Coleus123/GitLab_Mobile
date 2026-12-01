package com.example.project.feature.mergerequests.data.model


data class MergeRequestDto(
    val id: Long,
    val iid: Long,
    val title: String,
    val state: String,
    val sourceBranch: String,
    val targetBranch: String,
)