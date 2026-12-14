package com.example.project.feature.user.data.repositoryimpl

import com.example.project.feature.user.data.datasource.local.UserDao
import com.example.project.feature.user.data.datasource.remote.UserRemoteDataSource
import com.example.project.feature.user.data.mapper.toDbModel
import com.example.project.feature.user.data.mapper.toEntity
import com.example.project.feature.user.domain.entity.UserEntity
import com.example.project.feature.user.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val remoteDataSource: UserRemoteDataSource,
    private val localDataSource: UserDao,
) : UserRepository {
    override suspend fun getUser(): UserEntity {
        val user = try {
            remoteDataSource.getUser().toEntity()
        } catch (e: Exception) {
            return localDataSource.getUser()?.toEntity() ?: throw e
        }
        localDataSource.insertUser(user.toDbModel())
        return user
    }
}