package com.example.project.feature.projects.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.project.feature.projects.data.model.local.ProjectDbModel

@Database(entities = [ProjectDbModel::class], version = 1)
abstract class ProjectsDatabase : RoomDatabase() {
    abstract fun projectsDao(): ProjectsDao
}