package com.example.project.feature.mergerequest.presentation.mapper

import com.example.project.feature.mergerequest.domain.model.MergeRequestEntity
import com.example.project.feature.mergerequest.domain.model.UserEntity
import com.example.project.feature.mergerequest.presentation.model.MergeRequestUiModel
import com.example.project.feature.mergerequest.presentation.model.UserUiModel

fun MergeRequestEntity.toUiModel(): MergeRequestUiModel = MergeRequestUiModel(
    id = id,
    iid = iid,
    title = title,
    description = description,
    state = state,
    createdAt = createdAt.substringBefore("T"),
    updatedAt = updatedAt.substringBefore("T"),
    mergedAt = mergedAt?.substringBefore("T"),
    closedAt = closedAt?.substringBefore("T"),
    targetBranch = targetBranch,
    sourceBranch = sourceBranch,
    author = author.toUiModel(),
    assignees = assignees.map { it.toUiModel() },
    reviewers = reviewers.map { it.toUiModel() },
    labels = labels,
    webUrl = webUrl,
    isDraft = isDraft,
    mergeStatus = mergeStatus,
    detailedMergeStatus = detailedMergeStatus,
    hasConflicts = hasConflicts,
    userNotesCount = userNotesCount,
    upvotes = upvotes,
    downvotes = downvotes,
    projectId = projectId,
)

fun UserEntity.toUiModel(): UserUiModel = UserUiModel(
    id = id,
    username = username,
    name = name,
    avatarUrl = avatarUrl,
)

