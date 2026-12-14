package com.example.project.feature.mergerequests.data.repositoryimpl

import com.example.project.feature.mergerequests.data.datasource.local.MergeRequestsDao
import com.example.project.feature.mergerequests.data.datasource.remote.MergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.mapper.toDbModels
import com.example.project.feature.mergerequests.data.mapper.toEntities
import com.example.project.feature.mergerequests.domain.entity.MergeRequestEntity
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository
import javax.inject.Inject

class MergeRequestsRepositoryImpl @Inject constructor(
    private val remoteDataSource: MergeRequestsRemoteDataSource,
    private val localDataSource: MergeRequestsDao,
) : MergeRequestsRepository {

    override suspend fun getMergeRequests(projectId: Long?): List<MergeRequestEntity> {
        return try {
            val remote = loadAllMergeRequestsFromRemote(projectId)
            localDataSource.insertMergeRequests(remote.toDbModels())
            remote
        } catch (e: Exception) {
            val local = localDataSource.getMergeRequests().toEntities()
            local
        }
    }

    private suspend fun loadAllMergeRequestsFromRemote(projectId: Long?): List<MergeRequestEntity> {
        val perPage = 20
        val result = mutableListOf<com.example.project.feature.mergerequests.data.model.remote.MergeRequestDto>()
        var page = 1
        while (true) {
            val chunk = remoteDataSource.getMergeRequests(projectId, page, perPage)
            if (chunk.isEmpty()) break
            result += chunk
            if (chunk.size < perPage) break
            page++
        }
        return result.toEntities()
    }
}