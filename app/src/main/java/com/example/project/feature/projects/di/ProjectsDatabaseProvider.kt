package com.example.project.feature.projects.di

import android.content.Context
import androidx.room.Room
import com.example.project.feature.projects.data.datasource.local.ProjectsDatabase

object ProjectsDatabaseProvider {
    @Volatile
    private var instance: ProjectsDatabase? = null

    fun get(context: Context): ProjectsDatabase =
        instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                ProjectsDatabase::class.java,
                "projects.db"
            ).build().also { instance = it }
        }
}