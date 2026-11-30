package com.example.project.feature.projects.data.datasource.remote

import com.example.project.feature.projects.data.model.ProjectDto


interface ProjectsRemoteDataSource {
    suspend fun getProjects(): List<ProjectDto>
}