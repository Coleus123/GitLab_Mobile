package com.example.project.feature.user.di

import android.content.Context
import androidx.room.Room
import com.example.project.feature.projects.data.datasource.local.ProjectsDatabase
import com.example.project.feature.user.data.datasource.local.UserDatabase

object UserDatabaseProvider {
    @Volatile
    private var instance: UserDatabase? = null

    fun get(context: Context): UserDatabase =
        instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                UserDatabase::class.java,
                "user.db"
            ).build().also { instance = it }
        }
}