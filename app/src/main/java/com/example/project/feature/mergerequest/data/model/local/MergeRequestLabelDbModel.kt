package com.example.project.feature.mergerequest.data.model.local

import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
    tableName = "merge_request_labels",
    primaryKeys = ["mergeRequestId", "label"],
    foreignKeys = [
        ForeignKey(
            entity = MergeRequestInfoDbModel::class,
            parentColumns = ["id"],
            childColumns = ["mergeRequestId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class MergeRequestLabelDbModel(
    val mergeRequestId: Long,
    val label: String
)