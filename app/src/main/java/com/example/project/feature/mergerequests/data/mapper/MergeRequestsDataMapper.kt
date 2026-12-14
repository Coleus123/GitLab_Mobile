package com.example.project.feature.mergerequests.data.mapper

import com.example.project.feature.mergerequests.data.model.local.MergeRequestDbModel
import com.example.project.feature.mergerequests.data.model.remote.MergeRequestDto
import com.example.project.feature.mergerequests.domain.entity.MergeRequestEntity

fun MergeRequestDto.toEntity(): MergeRequestEntity = MergeRequestEntity(
    id = id,
    iid = iid,
    projectId = projectId,
    title = title,
    state = state,
    sourceBranch = sourceBranch,
    targetBranch = targetBranch,
)

@JvmName("MergeRequestDtoToEntities")
fun List<MergeRequestDto>.toEntities(): List<MergeRequestEntity> = map { it.toEntity() }

fun MergeRequestEntity.toDbModel(): MergeRequestDbModel = MergeRequestDbModel(
    id = id,
    iid = iid,
    projectId = projectId,
    title = title,
    state = state,
    sourceBranch = sourceBranch,
    targetBranch = targetBranch,
)

@JvmName("MergeRequestEntityToDbModels")
fun List<MergeRequestEntity>.toDbModels(): List<MergeRequestDbModel> = map { it.toDbModel() }

fun MergeRequestDbModel.toEntity(): MergeRequestEntity = MergeRequestEntity(
    id = id,
    iid = iid,
    projectId = projectId,
    title = title,
    state = state,
    sourceBranch = sourceBranch,
    targetBranch = targetBranch,
)

@JvmName("MergeRequestDbModelToEntities")
fun List<MergeRequestDbModel>.toEntities(): List<MergeRequestEntity> = map { it.toEntity() }