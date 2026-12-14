package com.example.project.feature.mergerequest.data.datasource.remote

import com.example.project.feature.mergerequest.data.model.remote.MergeRequestDto
import javax.inject.Inject

class RemoteMergeRequestDataSourceImpl @Inject constructor(
    private val mergeRequestApi: MergeRequestApi
) : RemoteMergeRequestDataSource {
    override suspend fun getMergeRequest(projectId: Long, mergeRequestIid: Long): MergeRequestDto =
        mergeRequestApi.getMergeRequestById(
            projectId = projectId,
            mergeRequestIid = mergeRequestIid,
        )
}