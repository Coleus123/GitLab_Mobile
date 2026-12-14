package com.example.project.feature.projects.data.datasource.remote

import com.example.project.feature.projects.data.model.remote.ProjectDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ProjectsApi {
    @GET("projects")
    suspend fun getProjects(
        @Query("membership") membership: Boolean? = null,
        @Query("owned") owned: Boolean? = null,
        @Query("simple") simple: Boolean? = null,
        @Query("per_page") perPage: Int? = 20,
        @Query("page") page: Int? = 1,
    ): List<ProjectDto>
}