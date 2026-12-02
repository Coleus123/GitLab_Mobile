package com.example.project.feature.project.di

import android.content.Context
import androidx.room.Room
import com.example.project.feature.project.data.datasource.local.ProjectDatabase


object ProjectDatabaseFactory {
    @Volatile
    private var instance: ProjectDatabase? = null

    fun get(context: Context): ProjectDatabase =
        instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                ProjectDatabase::class.java,
                "project.db"
            ).build().also { instance = it }
        }
}