package com.example.project.feature.projects.data.mapper

import com.example.project.feature.projects.data.model.local.ProjectDbModel
import com.example.project.feature.projects.data.model.remote.ProjectDto
import com.example.project.feature.projects.domain.entity.ProjectEntity

fun ProjectDto.toEntity(): ProjectEntity = ProjectEntity(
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

fun ProjectDbModel.toEntity(): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    webUrl = webUrl
)
@JvmName("ProjectDtoToEntities")
fun List<ProjectDto>.toEntities(): List<ProjectEntity> =
    map { it.toEntity() }



fun List<ProjectEntity>.toDbModels(): List<ProjectDbModel> =
    map { it.toDbModel() }


@JvmName("ProjectDbModelToEntities")
fun List<ProjectDbModel>.toEntities(): List<ProjectEntity> =
    map { it.toEntity() }