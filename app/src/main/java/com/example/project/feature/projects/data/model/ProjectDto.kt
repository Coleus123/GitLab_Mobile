package com.example.project.feature.projects.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProjectDto(
    val id: Long,
    val name: String,
    val description: String,
    @SerialName("web_url")val webUrl: String
)