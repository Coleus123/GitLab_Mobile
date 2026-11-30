package com.example.project.feature.project.data.datasource.remote

import com.example.project.feature.project.data.model.ProjectDto
import com.example.project.feature.project.domain.entity.ProjectEntity

interface ProjectRemoteDataSource {
    suspend fun getProject(id: Long): ProjectDto
}