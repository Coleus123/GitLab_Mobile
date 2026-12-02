package com.example.project.feature.projects.data.mapper

import com.example.project.feature.projects.data.model.ProjectDto
import com.example.project.feature.projects.data.model.local.ProjectDbModel
import com.example.project.feature.projects.domain.entity.ProjectEntity

fun ProjectDto.toProjectEntity(): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    webUrl = webUrl,
)

fun ProjectEntity.toDbModel(): ProjectDbModel = ProjectDbModel(
    id = id,
    name = name,
    description = description,
    webUrl = webUrl
)

fun ProjectDbModel.toProjectEntity(): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    webUrl = webUrl
)
@JvmName("ProjectDtoToEntities")
fun List<ProjectDto>.toProjectEntities(): List<ProjectEntity> =
    map { it.toProjectEntity() }



fun List<ProjectEntity>.toDbModels(): List<ProjectDbModel> =
    map { it.toDbModel() }


@JvmName("ProjectDbModelToEntities")
fun List<ProjectDbModel>.toProjectEntities(): List<ProjectEntity> =
    map { it.toProjectEntity() }