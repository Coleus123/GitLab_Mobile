package com.example.project.feature.project.data.mapper

import com.example.project.feature.project.data.model.ProjectDto
import com.example.project.feature.project.data.model.ProjectStatisticsDto
import com.example.project.feature.project.domain.entity.ProjectEntity
import com.example.project.feature.project.domain.entity.ProjectStatisticsEntity

fun ProjectDto.toEntity(): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    pathWithNamespace = pathWithNamespace,
    lastActivityAt = lastActivityAt,
    visibility = visibility,
    starCount = starCount,
    statistics = statistics?.toEntity(),
)

fun ProjectStatisticsDto.toEntity(): ProjectStatisticsEntity = ProjectStatisticsEntity(
    commitCount = commitCount
)