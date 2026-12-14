package com.example.project.feature.mergerequest.data.model.local

import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
    tableName = "merge_request_users",
    primaryKeys = ["mergeRequestId", "userId", "role"],
    foreignKeys = [
        ForeignKey(
            entity = MergeRequestInfoDbModel::class,
            parentColumns = ["id"],
            childColumns = ["mergeRequestId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class MergeRequestUserDbModel(
    val mergeRequestId: Long,
    val userId: Long,
    val role: String,
    val username: String,
    val name: String,
    val avatarUrl: String?
)