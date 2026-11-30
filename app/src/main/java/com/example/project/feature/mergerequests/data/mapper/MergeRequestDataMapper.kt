package com.example.project.feature.mergerequests.data.mapper

import com.example.project.feature.mergerequests.data.model.MergeRequestDto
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

fun List<MergeRequestDto>.toEntity(): List<MergeRequestEntity> {
    return map { it.toEntity() }
}