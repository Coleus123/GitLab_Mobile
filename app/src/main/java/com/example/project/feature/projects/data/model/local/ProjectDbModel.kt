package com.example.project.feature.projects.data.model.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class ProjectDbModel(
    @PrimaryKey val id: Long,
    val name: String,
    val description: String?,
    @ColumnInfo("web_url") val webUrl: String
)
