package com.example.project.feature.mergerequests.data.mapper

import com.example.project.feature.mergerequests.data.model.MergeRequestDto
import com.example.project.feature.mergerequests.data.model.local.MergeRequestDbModel
import com.example.project.feature.mergerequests.domain.entity.MergeRequestEntity

fun MergeRequestDto.toEntity(): MergeRequestEntity {
    return MergeRequestEntity(
        id = id,
        iid = iid,
        title = title,
        state = state,
        sourceBranch = sourceBranch,
        targetBranch = targetBranch,
    )
}

@JvmName("MergeRequestDtoToEntities")
fun List<MergeRequestDto>.toEntities(): List<MergeRequestEntity> {
    return map { it.toEntity() }
}

fun MergeRequestEntity.toDbModel(): MergeRequestDbModel {
    return MergeRequestDbModel(
        id = id,
        iid = iid,
        title = title,
        state = state,
        sourceBranch = sourceBranch,
        targetBranch = targetBranch,
    )
}

@JvmName("MergeRequestEntityToDbModels")
fun List<MergeRequestEntity>.toDbModels(): List<MergeRequestDbModel> {
    return map { it.toDbModel() }
}

fun MergeRequestDbModel.toEntity(): MergeRequestEntity {
    return MergeRequestEntity(
        id = id,
        iid = iid,
        title = title,
        state = state,
        sourceBranch = sourceBranch,
        targetBranch = targetBranch,
    )
}

@JvmName("MergeRequestDbModelToEntities")
fun List<MergeRequestDbModel>.toEntities(): List<MergeRequestEntity> {
    return map { it.toEntity() }
}