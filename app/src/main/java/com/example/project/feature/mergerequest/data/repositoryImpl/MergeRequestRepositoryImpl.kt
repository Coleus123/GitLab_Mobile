package com.example.project.feature.mergerequest.data.repositoryImpl

import com.example.project.feature.mergerequest.data.datasource.local.MergeRequestDao
import com.example.project.feature.mergerequest.data.datasource.remote.RemoteMergeRequestDataSource
import com.example.project.feature.mergerequest.data.mapper.toDbModel
import com.example.project.feature.mergerequest.data.mapper.toEntity
import com.example.project.feature.mergerequest.domain.model.MergeRequestEntity
import com.example.project.feature.mergerequest.domain.repository.MergeRequestRepository
import javax.inject.Inject

class MergeRequestRepositoryImpl @Inject constructor(
    private val remoteMergeRequestDataSource: RemoteMergeRequestDataSource,
    private val localMergeRequestDataSource: MergeRequestDao,
) : MergeRequestRepository {

    override suspend fun getMergeRequest(
        projectId: Long,
        mergeRequestIid: Long,
    ): MergeRequestEntity {
        return try {
            val dto = remoteMergeRequestDataSource
                .getMergeRequest(projectId = projectId, mergeRequestIid = mergeRequestIid)
            localMergeRequestDataSource.saveMergeRequest(dto.toEntity().toDbModel())
            dto.toEntity()
        } catch (e: Exception) {
            val local = localMergeRequestDataSource
                .getByProjectAndIid(projectId = projectId, iid = mergeRequestIid)
                ?: throw e
            local.toEntity()
        }
    }
}