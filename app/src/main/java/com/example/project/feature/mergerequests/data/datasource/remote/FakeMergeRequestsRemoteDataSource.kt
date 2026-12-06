package com.example.project.feature.mergerequests.data.datasource.remote

import com.example.project.core.network.simulateNetwork
import com.example.project.feature.mergerequests.data.model.MergeRequestDto
import javax.inject.Inject

class FakeMergeRequestsRemoteDataSource @Inject constructor() : MergeRequestsRemoteDataSource {
    override suspend fun getMergeRequests(projectId: Long): List<MergeRequestDto> {
        simulateNetwork()
        return listOf(
            MergeRequestDto(
                1, 1, "MR", "opened",
                "TestBranch1", "TestBranch2",
            )
        )
    }
}