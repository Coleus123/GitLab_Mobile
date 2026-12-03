package com.example.project.feature.mergerequests.data.datasource.remote

import com.example.project.feature.mergerequests.data.model.MergeRequestDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MergeRequestsApi {
    @GET("projects/{id}/merge_requests")
    suspend fun getMergeRequests(
        @Path("id") projectId: Long,
        @Query("state") state: String? = null
    ): List<MergeRequestDto>
}