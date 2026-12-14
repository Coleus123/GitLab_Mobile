package com.example.project.feature.projects.domain.entity

data class ProjectEntity(
    val id: Long,
    val name: String,
    val description: String?,
    val webUrl: String,
)