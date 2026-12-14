package com.example.project.feature.project.data.repositoryimpl

import com.example.project.feature.project.data.datasource.local.ProjectDao
import com.example.project.feature.project.data.datasource.remote.ProjectRemoteDataSource
import com.example.project.feature.project.data.mapper.toDbModel
import com.example.project.feature.project.data.mapper.toEntity
import com.example.project.feature.project.domain.entity.ProjectEntity
import com.example.project.feature.project.domain.repository.ProjectRepository
import javax.inject.Inject

class ProjectRepositoryImpl @Inject constructor(
    private val remoteDataSource: ProjectRemoteDataSource,
    private val localDataSource: ProjectDao
) : ProjectRepository {

    override suspend fun getProject(projectId: Long): ProjectEntity {
        val project = try {
            remoteDataSource.getProject(projectId).toEntity()
        } catch (e: Exception) {
            return localDataSource.getProjectById(projectId)?.toEntity() ?: throw e
        }
        localDataSource.insertProject(project.toDbModel())
        return project
    }
}