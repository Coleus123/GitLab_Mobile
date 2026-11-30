package com.example.project.feature.mergerequests.data.repositoryimpl

import com.example.project.feature.mergerequests.data.datasource.remote.MergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.mapper.toEntity
import com.example.project.feature.mergerequests.domain.entity.MergeRequestEntity
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository

class MergeRequestsRepositoryImpl(
    private val remoteDataSource: MergeRequestsRemoteDataSource,
) : MergeRequestsRepository {
    override suspend fun getMergeRequests(projectId: Long): List<MergeRequestEntity> {
        return remoteDataSource.getMergeRequests(projectId).toEntity()
    }
}