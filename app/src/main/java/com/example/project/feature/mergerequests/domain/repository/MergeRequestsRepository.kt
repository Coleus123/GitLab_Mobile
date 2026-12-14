package com.example.project.feature.mergerequests.domain.repository

import com.example.project.feature.mergerequests.domain.entity.MergeRequestEntity

interface MergeRequestsRepository {
    suspend fun getMergeRequests(projectId: Long?): List<MergeRequestEntity>
}