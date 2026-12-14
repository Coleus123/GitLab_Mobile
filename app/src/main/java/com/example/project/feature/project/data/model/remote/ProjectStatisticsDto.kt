package com.example.project.feature.project.data.model.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProjectStatisticsDto(
    @SerialName("commit_count") val commitCount: Int
)