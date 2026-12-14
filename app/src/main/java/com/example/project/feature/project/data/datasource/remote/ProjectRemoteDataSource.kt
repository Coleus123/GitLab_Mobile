package com.example.project.feature.project.data.datasource.remote

import com.example.project.feature.project.data.model.remote.ProjectDto

interface ProjectRemoteDataSource {
    suspend fun getProject(id: Long): ProjectDto
}