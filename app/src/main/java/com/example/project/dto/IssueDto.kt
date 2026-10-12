package com.example.project.dto

data class IssueDto(
    val id: Long,
    val iid: Long,
    val title: String,
    val state: String,
    val author: UserDto
)