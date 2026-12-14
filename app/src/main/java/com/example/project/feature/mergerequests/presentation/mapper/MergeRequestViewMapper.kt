package com.example.project.feature.mergerequests.presentation.mapper

import com.example.project.feature.mergerequests.domain.entity.MergeRequestEntity
import com.example.project.feature.mergerequests.presentation.model.MergeRequestUiModel

fun MergeRequestEntity.toUiModel(): MergeRequestUiModel = MergeRequestUiModel(
    id = id,
    iid = iid,
    projectId = projectId,
    title = title,
    state = state,
    sourceBranch = sourceBranch,
    targetBranch = targetBranch,
)

fun List<MergeRequestEntity>.toUiModels(): List<MergeRequestUiModel> = map { it.toUiModel() }