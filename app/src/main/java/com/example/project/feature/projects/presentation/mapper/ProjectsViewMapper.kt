package com.example.project.feature.projects.presentation.mapper

import com.example.project.feature.projects.domain.entity.ProjectEntity
import com.example.project.feature.projects.presentation.model.ProjectUiModel

fun ProjectEntity.toUiModel(): ProjectUiModel = ProjectUiModel(
    id = id,
    title = name,
    description = description,
)

fun List<ProjectEntity>.toUiModels(): List<ProjectUiModel> =
    map { it.toUiModel() }