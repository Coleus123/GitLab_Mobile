package com.example.project.feature.project.presentation.mapper

import com.example.project.feature.project.domain.entity.ProjectEntity
import com.example.project.feature.project.domain.entity.ProjectStatisticsEntity
import com.example.project.feature.project.presentation.model.ProjectStatisticsUiModel
import com.example.project.feature.project.presentation.model.ProjectUiState

fun ProjectEntity.toUiModel(): ProjectUiState = ProjectUiState(
    name = name,
    pathWithNamespace = pathWithNamespace,
    visibility = visibility,
    starCount = starCount,
    lastActivityAt = lastActivityAt?.substringBefore("T"),
    statistics = statistics?.toUiModel(),
)

fun ProjectStatisticsEntity.toUiModel(): ProjectStatisticsUiModel = ProjectStatisticsUiModel(
    commitCount = commitCount,
)