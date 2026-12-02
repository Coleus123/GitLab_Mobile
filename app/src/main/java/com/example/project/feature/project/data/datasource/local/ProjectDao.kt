package com.example.project.feature.project.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.project.feature.project.data.model.local.ProjectDbModel

@Dao
interface ProjectDao {
    @Query("SELECT * FROM project_details WHERE id = :id")
    suspend fun getProjectById(id: Long): ProjectDbModel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: ProjectDbModel)
}