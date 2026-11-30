package com.example.project.feature.mergerequests.data.model

import com.example.project.feature.user.data.model.UserDto

data class MergeRequestDto(
    val id: Long,
    val iid: Long,
    val title: String,
    val state: String,
    val sourceBranch: String,
    val targetBranch: String,
    val author: UserDto
)