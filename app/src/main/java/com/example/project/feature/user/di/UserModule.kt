package com.example.project.feature.user.di

import com.example.project.feature.user.data.datasource.local.FakeUserDao
import com.example.project.feature.user.data.datasource.local.UserDao
import com.example.project.feature.user.data.datasource.remote.FakeUserRemoteDataSource
import com.example.project.feature.user.data.datasource.remote.UserRemoteDataSource
import com.example.project.feature.user.data.repositoryimpl.UserRepositoryImpl
import com.example.project.feature.user.domain.repository.UserRepository
import dagger.Binds
import dagger.Module

@Module
interface UserModule {

    @Binds
    fun bindUserRemoteDataSource(
        fakeUserRemoteDataSource: FakeUserRemoteDataSource
    ): UserRemoteDataSource

    @Binds
    fun bindUserLocalDataSource(
        fakeUserDao: FakeUserDao
    ): UserDao

    @Binds
    fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository
}