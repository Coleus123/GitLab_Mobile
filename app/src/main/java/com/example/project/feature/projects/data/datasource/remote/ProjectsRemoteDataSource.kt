package com.example.project.feature.projects.data.datasource.remote

import com.example.project.feature.projects.data.model.remote.ProjectDto


interface ProjectsRemoteDataSource {
    suspend fun getProjects(page: Int, perPage: Int): List<ProjectDto>
}