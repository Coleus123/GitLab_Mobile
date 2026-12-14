package com.example.project.feature.user.data.model.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserDbModel(
    @PrimaryKey
    val localId: Int = 1,
    val id: Long,
    val username: String,
    val name: String,
    val avatarUrl: String?,
    val bio: String?,
    val location: String?,
    val organization: String?,
    val jobTitle: String?,
    val websiteUrl: String?,
    val github: String?,
    val linkedin: String?,
    val followers: Int = 0,
    val following: Int = 0,
    val createdAt: String?,
    val lastActivityOn: String?,
)