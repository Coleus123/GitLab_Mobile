package com.example.project.feature.projects.data.repositoryimpl

import com.example.project.feature.projects.data.datasource.local.ProjectsDao
import com.example.project.feature.projects.data.datasource.remote.ProjectsRemoteDataSource
import com.example.project.feature.projects.data.mapper.toDbModels
import com.example.project.feature.projects.data.mapper.toEntities
import com.example.project.feature.projects.domain.entity.ProjectEntity
import com.example.project.feature.projects.domain.repository.ProjectsRepository
import javax.inject.Inject

class ProjectsRepositoryImpl @Inject constructor(
    private val remoteDataSource: ProjectsRemoteDataSource,
    private val localDataSource: ProjectsDao
) : ProjectsRepository {


    override suspend fun getProjects(): List<ProjectEntity> {
        val localProjects = localDataSource.getProjects()
        if(localProjects.isNotEmpty()){
            return localProjects.toEntities()
        }
        val remoteProjects = remoteDataSource.getProjects().toEntities()
        localDataSource.insertProjects(remoteProjects.toDbModels())
        return remoteProjects
    }
}