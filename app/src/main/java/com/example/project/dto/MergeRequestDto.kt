package com.example.project.dto

data class MergeRequestDto(
    val id: Long,
    val iid: Long,
    val title: String,
    val state: String,
    val sourceBranch: String,
    val targetBranch: String,
    val author: UserDto
)