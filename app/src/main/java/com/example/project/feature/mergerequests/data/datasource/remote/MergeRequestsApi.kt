package com.example.project.feature.mergerequests.data.datasource.remote

import com.example.project.feature.mergerequests.data.model.remote.MergeRequestDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MergeRequestsApi {

    @GET("projects/{id}/merge_requests")
    suspend fun getProjectMergeRequests(
        @Path("id") projectId: Long,
        @Query("state") state: String? = null,
        @Query("per_page") perPage: Int? = 20,
        @Query("page") page: Int? = 1,
    ): List<MergeRequestDto>

    @GET("merge_requests")
    suspend fun getUserMergeRequests(
        @Query("state") state: String? = null,
        @Query("per_page") perPage: Int? = 20,
        @Query("page") page: Int? = 1,
    ): List<MergeRequestDto>
}