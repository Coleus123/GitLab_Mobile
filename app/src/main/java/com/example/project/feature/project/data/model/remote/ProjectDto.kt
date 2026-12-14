package com.example.project.feature.project.data.model.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProjectDto(
    val id: Long,
    val name: String,
    @SerialName("path_with_namespace")val pathWithNamespace: String,
    val description: String?,
    val visibility: String?,
    @SerialName("star_count") val starCount: Int,
    @SerialName("last_activity_at")val lastActivityAt: String?,
    val statistics: ProjectStatisticsDto?,
)