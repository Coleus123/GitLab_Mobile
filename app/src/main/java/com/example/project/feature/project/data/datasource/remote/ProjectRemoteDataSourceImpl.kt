package com.example.project.feature.project.data.datasource.remote

import com.example.project.feature.project.data.model.remote.ProjectDto
import javax.inject.Inject

class ProjectRemoteDataSourceImpl @Inject constructor(
    val projectApi: ProjectApi
) : ProjectRemoteDataSource {
    override suspend fun getProject(id: Long): ProjectDto = projectApi.getProject(id)
}