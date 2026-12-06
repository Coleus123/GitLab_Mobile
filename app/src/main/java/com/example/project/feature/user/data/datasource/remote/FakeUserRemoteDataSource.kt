package com.example.project.feature.user.data.datasource.remote

import com.example.project.core.network.simulateNetwork
import com.example.project.feature.user.data.model.UserDto
import javax.inject.Inject

class FakeUserRemoteDataSource @Inject constructor() : UserRemoteDataSource {
    override suspend fun getUser(id: Long): UserDto {
        simulateNetwork()
        return UserDto(id, "user$id", "User $id", null)
    }
}