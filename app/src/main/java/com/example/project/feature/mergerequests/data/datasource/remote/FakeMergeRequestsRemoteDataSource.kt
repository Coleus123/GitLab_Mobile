package com.example.project.feature.mergerequests.data.datasource.remote

import com.example.project.core.network.simulateNetwork
import com.example.project.feature.mergerequests.data.model.MergeRequestDto
import com.example.project.feature.user.data.model.UserDto

class FakeMergeRequestsRemoteDataSource : MergeRequestsRemoteDataSource {
    override suspend fun getMergeRequests(projectId: Long): List<MergeRequestDto> {
        simulateNetwork()
        return listOf(
            MergeRequestDto(
                1, 1, "MR", "opened",
                "TestBranch1", "TestBranch2",
                UserDto(1, "username", "name", null)
            )
        )
    }
}