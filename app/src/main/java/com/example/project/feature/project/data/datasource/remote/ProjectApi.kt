package com.example.project.feature.project.data.datasource.remote

import com.example.project.feature.project.data.model.remote.ProjectDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProjectApi {
    @GET("projects/{id}")
    suspend fun getProject(
        @Path("id") projectId: Long,
        @Query("statistics") statistics: Boolean = true
    ): ProjectDto
}