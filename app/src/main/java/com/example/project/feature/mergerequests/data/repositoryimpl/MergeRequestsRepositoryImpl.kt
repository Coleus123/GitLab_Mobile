package com.example.project.feature.mergerequests.data.repositoryimpl

import com.example.project.feature.mergerequests.data.datasource.local.MergeRequestDao
import com.example.project.feature.mergerequests.data.datasource.remote.MergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.mapper.toDbModels
import com.example.project.feature.mergerequests.data.mapper.toEntities
import com.example.project.feature.mergerequests.domain.entity.MergeRequestEntity
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository

class MergeRequestsRepositoryImpl(
    private val remoteDataSource: MergeRequestsRemoteDataSource,
    private val localDataSource: MergeRequestDao
) : MergeRequestsRepository {
    override suspend fun getMergeRequests(projectId: Long): List<MergeRequestEntity> {
        val mergeRequests = remoteDataSource.getMergeRequests(projectId).toEntities()
        localDataSource.insertMergeRequests(mergeRequests.toDbModels())
        return mergeRequests
    }
}