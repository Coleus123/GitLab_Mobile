package com.example.project.feature.user.data.repositoryimpl

import com.example.project.feature.user.data.datasource.remote.UserRemoteDataSource
import com.example.project.feature.user.data.mapper.toEntity
import com.example.project.feature.user.domain.entity.UserEntity
import com.example.project.feature.user.domain.repository.UserRepository

class UserRepositoryImpl(
    private val remoteDataSource: UserRemoteDataSource,
) : UserRepository {
    override suspend fun getUser(id: Long): UserEntity {
        return remoteDataSource.getUser(id).toEntity()
    }
}