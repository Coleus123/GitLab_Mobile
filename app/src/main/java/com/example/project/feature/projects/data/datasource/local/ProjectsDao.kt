package com.example.project.feature.projects.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.project.feature.projects.data.model.local.ProjectDbModel

@Dao
interface ProjectsDao {
    @Query("SELECT * FROM projects")
    suspend fun getProjects() : List<ProjectDbModel>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProjects(projects: List<ProjectDbModel>)
}