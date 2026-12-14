package com.example.project.feature.mergerequest.data.datasource.remote

import com.example.project.feature.mergerequest.data.model.remote.MergeRequestDto

interface RemoteMergeRequestDataSource {
    suspend fun getMergeRequest(projectId: Long, mergeRequestIid: Long): MergeRequestDto
}
