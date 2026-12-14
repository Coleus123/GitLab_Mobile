package com.example.project.feature.project.data.mapper

import com.example.project.feature.project.data.model.local.ProjectDbModel
import com.example.project.feature.project.data.model.local.ProjectStatisticsDbModel
import com.example.project.feature.project.data.model.remote.ProjectDto
import com.example.project.feature.project.data.model.remote.ProjectStatisticsDto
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

fun ProjectEntity.toDbModel(): ProjectDbModel = ProjectDbModel(
    id = id,
    name = name,
    pathWithNamespace = pathWithNamespace,
    description = description,
    visibility = visibility,
    starCount = starCount,
    lastActivityAt = lastActivityAt,
    statistics = statistics?.toDbModel()
)

fun ProjectStatisticsEntity.toDbModel(): ProjectStatisticsDbModel = ProjectStatisticsDbModel(
    commitCount = commitCount
)

fun ProjectDbModel.toEntity(): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    pathWithNamespace = pathWithNamespace,
    lastActivityAt = lastActivityAt,
    visibility = visibility,
    starCount = starCount,
    statistics = statistics?.toEntity()
)

fun ProjectStatisticsDbModel.toEntity(): ProjectStatisticsEntity = ProjectStatisticsEntity(
    commitCount = commitCount
)