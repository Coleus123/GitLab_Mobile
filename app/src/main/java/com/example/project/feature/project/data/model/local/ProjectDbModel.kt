package com.example.project.feature.project.data.model.local

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "project_details")
data class ProjectDbModel(
    @PrimaryKey val id: Long,
    val name: String,
    @ColumnInfo("path_with_namespace") val pathWithNamespace: String,
    val description: String?,
    val visibility: String?,
    @ColumnInfo("star_count") val starCount: Int,
    @ColumnInfo("last_activity_at")val lastActivityAt: String?,
    @Embedded val statistics: ProjectStatisticsDbModel?
)