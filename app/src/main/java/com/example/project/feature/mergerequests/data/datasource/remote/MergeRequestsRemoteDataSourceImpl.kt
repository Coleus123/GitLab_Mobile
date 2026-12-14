package com.example.project.feature.mergerequests.data.datasource.remote

import com.example.project.feature.mergerequests.data.model.remote.MergeRequestDto
import javax.inject.Inject

class MergeRequestsRemoteDataSourceImpl @Inject constructor(
    private val mergeRequestsApi: MergeRequestsApi,
): MergeRequestsRemoteDataSource {
    override suspend fun getMergeRequests(
        projectId: Long?,
        page: Int,
        perPage: Int
    ): List<MergeRequestDto> {
        return when (projectId) {
            null -> mergeRequestsApi.getUserMergeRequests(
                perPage = perPage,
                page = page
            )
            else -> mergeRequestsApi.getProjectMergeRequests(
                projectId = projectId,
                perPage = perPage,
                page = page
            )
        }
    }
}