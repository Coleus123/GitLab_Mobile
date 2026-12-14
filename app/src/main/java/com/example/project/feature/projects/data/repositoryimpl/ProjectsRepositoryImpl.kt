package com.example.project.feature.projects.data.repositoryimpl

import com.example.project.feature.projects.data.datasource.local.ProjectsDao
import com.example.project.feature.projects.data.datasource.remote.ProjectsRemoteDataSource
import com.example.project.feature.projects.data.mapper.toDbModels
import com.example.project.feature.projects.data.mapper.toEntities
import com.example.project.feature.projects.data.model.remote.ProjectDto
import com.example.project.feature.projects.domain.entity.ProjectEntity
import com.example.project.feature.projects.domain.repository.ProjectsRepository
import javax.inject.Inject

class ProjectsRepositoryImpl @Inject constructor(
    private val remoteDataSource: ProjectsRemoteDataSource,
    private val localDataSource: ProjectsDao
) : ProjectsRepository {
    override suspend fun getProjects(): List<ProjectEntity> {
        val projects = try {
            loadAllProjectsFromRemote()
        } catch (e: Exception) {
            return localDataSource.getProjects().toEntities()
        }
        localDataSource.insertProjects(projects.toDbModels())
        return projects
    }

    private suspend fun loadAllProjectsFromRemote(): List<ProjectEntity> {
        val perPage = 20
        val result = mutableListOf<ProjectDto>()
        var page = 1
        while (true) {
            val chunk = remoteDataSource.getProjects(page = page, perPage = perPage)
            if (chunk.isEmpty()) break
            result += chunk
            if (chunk.size < perPage) break
            page++
        }
        return result.toEntities()
    }
}