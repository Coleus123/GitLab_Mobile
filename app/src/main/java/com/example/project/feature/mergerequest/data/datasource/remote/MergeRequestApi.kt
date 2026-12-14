package com.example.project.feature.mergerequest.data.datasource.remote

import com.example.project.feature.mergerequest.data.model.remote.MergeRequestDto
import retrofit2.http.GET
import retrofit2.http.Path

interface MergeRequestApi {
    @GET("projects/{projectId}/merge_requests/{mergeRequestIid}")
    suspend fun getMergeRequestById(
        @Path("projectId") projectId: Long,
        @Path("mergeRequestIid") mergeRequestIid: Long,
    ): MergeRequestDto
}