package com.example.project.feature.mergerequest.data.model.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "merge_requests")
data class MergeRequestInfoDbModel(
    @PrimaryKey val id: Long,
    val iid: Long,
    val projectId: Long,
    val title: String,
    val description: String?,
    val state: String,
    val createdAt: String,
    val updatedAt: String,
    val mergedAt: String?,
    val closedAt: String?,
    val targetBranch: String,
    val sourceBranch: String,
    val authorId: Long,
    val webUrl: String,
    val isDraft: Boolean,
    val mergeStatus: String?,
    val detailedMergeStatus: String?,
    val hasConflicts: Boolean?,
    val userNotesCount: Int,
    val upvotes: Int,
    val downvotes: Int,
    val shouldRemoveSourceBranch: Boolean?,
    val squash: Boolean?
)