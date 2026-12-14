package com.example.project.feature.mergerequests.domain.entity

data class MergeRequestEntity(
    val id: Long,
    val iid: Long,
    val projectId: Long,
    val title: String,
    val state: String,
    val sourceBranch: String,
    val targetBranch: String,
)