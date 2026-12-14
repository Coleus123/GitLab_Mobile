package com.example.project.feature.mergerequest.data.mapper

import com.example.project.feature.mergerequest.data.model.local.MergeRequestDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestInfoDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestLabelDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestUserDbModel
import com.example.project.feature.mergerequest.data.model.remote.MergeRequestDto
import com.example.project.feature.mergerequest.data.model.remote.UserDto
import com.example.project.feature.mergerequest.domain.model.MergeRequestEntity
import com.example.project.feature.mergerequest.domain.model.UserEntity

fun MergeRequestDto.toEntity(): MergeRequestEntity = MergeRequestEntity(
    id = id,
    iid = iid,
    projectId = projectId,
    title = title,
    description = description,
    state = state,
    createdAt = createdAt,
    updatedAt = updatedAt,
    mergedAt = mergedAt,
    closedAt = closedAt,
    targetBranch = targetBranch,
    sourceBranch = sourceBranch,
    author = author.toEntity(),
    assignees = assignees.map { it.toEntity() },
    reviewers = reviewers.map { it.toEntity() },
    labels = labels,
    webUrl = webUrl,
    isDraft = draft || workInProgress,
    mergeStatus = mergeStatus,
    detailedMergeStatus = detailedMergeStatus,
    hasConflicts = hasConflicts,
    userNotesCount = userNotesCount,
    upvotes = upvotes,
    downvotes = downvotes,
    shouldRemoveSourceBranch = shouldRemoveSourceBranch,
    squash = squash,
)

fun UserDto.toEntity(): UserEntity = UserEntity(
    id = id,
    username = username,
    name = name,
    avatarUrl = avatarUrl,
)

fun MergeRequestDbModel.toEntity(): MergeRequestEntity = MergeRequestEntity(
    id = info.id,
    iid = info.iid,
    projectId = info.projectId,
    title = info.title,
    description = info.description,
    state = info.state,
    createdAt = info.createdAt,
    updatedAt = info.updatedAt,
    mergedAt = info.mergedAt,
    closedAt = info.closedAt,
    targetBranch = info.targetBranch,
    sourceBranch = info.sourceBranch,
    author = users.first { it.role == "author" }.toEntity(),
    assignees = users.filter { it.role == "assignee" }.map { it.toEntity() },
    reviewers = users.filter { it.role == "reviewer" }.map { it.toEntity() },
    labels = labels.map { it.label },
    webUrl = info.webUrl,
    isDraft = info.isDraft,
    mergeStatus = info.mergeStatus,
    detailedMergeStatus = info.detailedMergeStatus,
    hasConflicts = info.hasConflicts,
    userNotesCount = info.userNotesCount,
    upvotes = info.upvotes,
    downvotes = info.downvotes,
    shouldRemoveSourceBranch = info.shouldRemoveSourceBranch,
    squash = info.squash,
)

fun MergeRequestUserDbModel.toEntity(): UserEntity = UserEntity(
    id = userId,
    username = username,
    name = name,
    avatarUrl = avatarUrl,
)

fun MergeRequestEntity.toDbModel(): MergeRequestDbModel = MergeRequestDbModel(
    info = MergeRequestInfoDbModel(
        id = id,
        iid = iid,
        projectId = projectId,
        title = title,
        description = description,
        state = state,
        createdAt = createdAt,
        updatedAt = updatedAt,
        mergedAt = mergedAt,
        closedAt = closedAt,
        targetBranch = targetBranch,
        sourceBranch = sourceBranch,
        authorId = author.id,
        webUrl = webUrl,
        isDraft = isDraft,
        mergeStatus = mergeStatus,
        detailedMergeStatus = detailedMergeStatus,
        hasConflicts = hasConflicts,
        userNotesCount = userNotesCount,
        upvotes = upvotes,
        downvotes = downvotes,
        shouldRemoveSourceBranch = shouldRemoveSourceBranch,
        squash = squash,
    ),
    users = buildList {
        add(author.toDbModel(id, "author"))
        assignees.forEach { add(it.toDbModel(id, "assignee")) }
        reviewers.forEach { add(it.toDbModel(id, "reviewer")) }
    },
    labels = labels.map { MergeRequestLabelDbModel(mergeRequestId = id, label = it) }
)

fun UserEntity.toDbModel(mergeRequestId: Long, role: String): MergeRequestUserDbModel = MergeRequestUserDbModel(
    mergeRequestId = mergeRequestId,
    userId = id,
    role = role,
    username = username,
    name = name,
    avatarUrl = avatarUrl,
)