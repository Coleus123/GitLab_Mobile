package com.example.project.feature.project.data.datasource.remote
import com.example.project.core.network.simulateNetwork
import com.example.project.feature.project.data.model.ProjectDto
import com.example.project.feature.project.data.model.ProjectStatisticsDto
import javax.inject.Inject

class FakeProjectRemoteDataSource @Inject constructor() : ProjectRemoteDataSource {

    override suspend fun getProject(id: Long): ProjectDto {
        simulateNetwork()
        return ProjectDto(
            id = id,
            name = "Project $id",
            description = "description",
            pathWithNamespace = "group/project-$id",
            visibility = "true",
            starCount = 1,
            lastActivityAt = "2000-01-01",
            statistics = ProjectStatisticsDto(
                commitCount = 2,
            ),
        )
    }
}