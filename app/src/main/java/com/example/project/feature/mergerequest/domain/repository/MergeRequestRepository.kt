package com.example.project.feature.mergerequest.domain.repository

import com.example.project.feature.mergerequest.domain.model.MergeRequestEntity

interface MergeRequestRepository {
    suspend fun getMergeRequest(projectId: Long, mergeRequestIid: Long): MergeRequestEntity
}