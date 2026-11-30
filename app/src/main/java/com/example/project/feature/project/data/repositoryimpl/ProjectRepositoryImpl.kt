package com.example.project.feature.project.data.repositoryimpl

import com.example.project.feature.project.data.datasource.remote.ProjectRemoteDataSource
import com.example.project.feature.project.data.mapper.toEntity
import com.example.project.feature.project.domain.entity.ProjectEntity
import com.example.project.feature.project.domain.repository.ProjectRepository

class ProjectRepositoryImpl(
    private val remoteDataSource: ProjectRemoteDataSource,
) : ProjectRepository {

    override suspend fun getProject(projectId: Long): ProjectEntity {
        return remoteDataSource.getProject(projectId).toEntity()
    }
}