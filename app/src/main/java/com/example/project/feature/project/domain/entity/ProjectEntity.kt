package com.example.project.feature.project.domain.entity

data class ProjectEntity(
    val id: Long,
    val name: String,
    val pathWithNamespace: String,
    val description: String?,
    val visibility: String?,
    val starCount: Int,
    val lastActivityAt: String?,
    val statistics: ProjectStatisticsEntity?,
)