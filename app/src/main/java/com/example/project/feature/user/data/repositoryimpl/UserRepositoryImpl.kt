package com.example.project.feature.user.data.repositoryimpl

import com.example.project.feature.projects.data.mapper.toDbModels
import com.example.project.feature.projects.data.mapper.toEntities
import com.example.project.feature.user.data.datasource.local.UserDao
import com.example.project.feature.user.data.datasource.remote.UserRemoteDataSource
import com.example.project.feature.user.data.mapper.toDbModel
import com.example.project.feature.user.data.mapper.toEntity
import com.example.project.feature.user.domain.entity.UserEntity
import com.example.project.feature.user.domain.repository.UserRepository

class UserRepositoryImpl(
    private val remoteDataSource: UserRemoteDataSource,
    private val localDataSource: UserDao,
) : UserRepository {
    override suspend fun getUser(id: Long): UserEntity {
        val localUser = localDataSource.getUserById(id)
        if (localUser != null) {
            return localUser.toEntity()
        }
        val remoteUser = remoteDataSource.getUser(id).toEntity()
        localDataSource.insertUser(remoteUser.toDbModel())
        return remoteUser
    }
}