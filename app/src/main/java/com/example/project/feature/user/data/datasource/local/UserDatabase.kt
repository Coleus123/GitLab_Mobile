package com.example.project.feature.user.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.project.feature.user.data.model.local.UserDbModel

@Database(
    entities = [UserDbModel::class],
    version = 1,
)
abstract class UserDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
}