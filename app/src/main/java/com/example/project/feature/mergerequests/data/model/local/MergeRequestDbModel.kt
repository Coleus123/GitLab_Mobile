package com.example.project.feature.mergerequests.data.model.local

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "merge_requests")
data class MergeRequestDbModel(
    @PrimaryKey val id: Long,
    val iid: Long,
    val title: String,
    val state: String,
    @ColumnInfo("source_branch") val sourceBranch: String,
    @ColumnInfo("target_branch") val targetBranch: String,
)