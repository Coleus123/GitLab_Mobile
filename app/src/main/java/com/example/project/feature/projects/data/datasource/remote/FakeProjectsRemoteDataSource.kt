package com.example.project.feature.projects.data.datasource.remote

import com.example.project.core.network.simulateNetwork
import com.example.project.feature.projects.data.model.ProjectDto
import javax.inject.Inject

class FakeProjectsRemoteDataSource @Inject constructor() : ProjectsRemoteDataSource {
    override suspend fun getProjects(): List<ProjectDto> {
        simulateNetwork()
        return listOf(
            ProjectDto(1, "Project 1", "description 1", "https://gitlab.com/1"),
            ProjectDto(2, "Project 2", "description 2", "https://gitlab.com/2"),
            ProjectDto(3, "Project 3", "description 3", "https://gitlab.com/3"),
        )
    }
}