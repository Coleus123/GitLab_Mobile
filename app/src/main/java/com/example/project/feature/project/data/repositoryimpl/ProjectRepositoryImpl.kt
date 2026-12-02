package com.example.project.feature.project.data.repositoryimpl

import com.example.project.feature.project.data.datasource.local.ProjectDao
import com.example.project.feature.project.data.datasource.remote.ProjectRemoteDataSource
import com.example.project.feature.project.data.mapper.toDbModel
import com.example.project.feature.project.data.mapper.toEntity
import com.example.project.feature.project.domain.entity.ProjectEntity
import com.example.project.feature.project.domain.repository.ProjectRepository

class ProjectRepositoryImpl(
    private val remoteDataSource: ProjectRemoteDataSource,
    private val localDataSource: ProjectDao
) : ProjectRepository {

    override suspend fun getProject(projectId: Long): ProjectEntity {
        val project = remoteDataSource.getProject(projectId).toEntity()
        localDataSource.insertProject(project.toDbModel())
        return project
    }
}