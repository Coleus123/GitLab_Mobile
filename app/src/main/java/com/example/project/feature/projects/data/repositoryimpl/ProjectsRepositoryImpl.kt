package com.example.project.feature.projects.data.repositoryimpl

import com.example.project.feature.projects.data.datasource.local.ProjectsDao
import com.example.project.feature.projects.data.datasource.remote.ProjectsRemoteDataSource
import com.example.project.feature.projects.data.mapper.toDbModels
import com.example.project.feature.projects.data.mapper.toProjectEntities
import com.example.project.feature.projects.domain.entity.ProjectEntity
import com.example.project.feature.projects.domain.repository.ProjectsRepository

class ProjectsRepositoryImpl(
    private val remoteDataSource: ProjectsRemoteDataSource,
    private val localDataSource: ProjectsDao
) : ProjectsRepository {


    override suspend fun getProjects(): List<ProjectEntity> {
        val projects = remoteDataSource.getProjects().toProjectEntities()
        localDataSource.insertProjects(projects.toDbModels())
        return projects
    }
}