package com.example.project.feature.mergerequests.data.datasource.remote

import com.example.project.feature.mergerequests.data.model.MergeRequestDto

interface MergeRequestsRemoteDataSource {
    suspend fun getMergeRequests(projectId: Long): List<MergeRequestDto>
}