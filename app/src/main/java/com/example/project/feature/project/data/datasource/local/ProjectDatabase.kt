package com.example.project.feature.project.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.project.feature.project.data.model.local.ProjectDbModel

@Database(entities = [ProjectDbModel::class], version = 1)
abstract class ProjectDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
}