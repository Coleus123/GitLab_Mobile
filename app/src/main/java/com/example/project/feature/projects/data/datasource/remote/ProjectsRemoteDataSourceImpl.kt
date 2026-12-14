package com.example.project.feature.projects.data.datasource.remote

import com.example.project.feature.projects.data.model.remote.ProjectDto
import javax.inject.Inject

class ProjectsRemoteDataSourceImpl @Inject constructor(
    private val projectsApi : ProjectsApi
) : ProjectsRemoteDataSource {
    override suspend fun getProjects(page: Int, perPage: Int): List<ProjectDto> {
        return projectsApi.getProjects(perPage = perPage, page = page)
    }
}