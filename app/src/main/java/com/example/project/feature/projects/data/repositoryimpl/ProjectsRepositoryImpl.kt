package com.example.project.feature.projects.data.repositoryimpl

import com.example.project.feature.projects.data.datasource.remote.ProjectsRemoteDataSource
import com.example.project.feature.projects.data.mapper.toProjectEntities
import com.example.project.feature.projects.domain.entity.ProjectEntity
import com.example.project.feature.projects.domain.repository.ProjectsRepository

class ProjectsRepositoryImpl(
    private val remoteDataSource: ProjectsRemoteDataSource,
) : ProjectsRepository {

    override suspend fun getProjects(): List<ProjectEntity> =
        remoteDataSource.getProjects().toProjectEntities()
}