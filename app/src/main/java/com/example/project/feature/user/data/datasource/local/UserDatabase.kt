package com.example.project.feature.user.data.datasource.local

import androidx.room.RoomDatabase

abstract class UserDatabase : RoomDatabase() {
    abstract suspend fun userDao() : UserDao
}