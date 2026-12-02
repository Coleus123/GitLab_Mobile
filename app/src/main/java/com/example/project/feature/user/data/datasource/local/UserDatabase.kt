package com.example.project.feature.user.data.datasource.local

import androidx.room.RoomDatabase

abstract class UserDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
}