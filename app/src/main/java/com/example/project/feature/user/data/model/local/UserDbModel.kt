package com.example.project.feature.user.data.model.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserDbModel(
    @PrimaryKey val id: Long,
    val username: String,
    val name: String,
    @ColumnInfo("avatar_url") val avatarUrl: String?
)