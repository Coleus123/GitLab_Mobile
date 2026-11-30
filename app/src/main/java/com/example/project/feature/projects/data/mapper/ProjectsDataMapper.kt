package com.example.project.feature.projects.data.mapper

import com.example.project.feature.projects.data.model.ProjectDto
import com.example.project.feature.projects.domain.entity.ProjectEntity

fun ProjectDto.toProjectEntity(): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    webUrl = webUrl,
)

fun List<ProjectDto>.toProjectEntities(): List<ProjectEntity> =
    map { it.toProjectEntity() }