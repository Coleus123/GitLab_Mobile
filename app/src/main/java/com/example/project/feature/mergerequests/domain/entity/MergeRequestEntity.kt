package com.example.project.feature.mergerequests.domain.entity

class MergeRequestEntity(
    val id: Long,
    val iid: Long,
    val title: String,
    val state: String,
    val sourceBranch: String,
    val targetBranch: String,
)