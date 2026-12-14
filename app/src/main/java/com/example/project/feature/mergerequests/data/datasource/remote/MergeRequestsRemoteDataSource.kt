package com.example.project.feature.mergerequests.data.datasource.remote

import com.example.project.feature.mergerequests.data.model.remote.MergeRequestDto

interface MergeRequestsRemoteDataSource {
    suspend fun getMergeRequests(
        projectId: Long?,
        page: Int,
        perPage: Int,
    ): List<MergeRequestDto>
}