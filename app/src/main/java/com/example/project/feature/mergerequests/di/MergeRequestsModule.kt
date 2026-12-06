package com.example.project.feature.mergerequests.di

import com.example.project.feature.mergerequests.data.datasource.local.FakeMergeRequestsDao
import com.example.project.feature.mergerequests.data.datasource.local.MergeRequestDao
import com.example.project.feature.mergerequests.data.datasource.remote.FakeMergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.datasource.remote.MergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.repositoryimpl.MergeRequestsRepositoryImpl
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository
import dagger.Binds
import dagger.Module

@Module
interface MergeRequestsModule {

    @Binds
    fun bindMergeRequestsRemoteDataSource(
        fakeMergeRequestsRemoteDataSource: FakeMergeRequestsRemoteDataSource
    ): MergeRequestsRemoteDataSource

    @Binds
    fun bindMergeRequestsLocalDataSource(
        fakeMergeRequestsDao: FakeMergeRequestsDao
    ): MergeRequestDao

    @Binds
    fun bindMergeRequestsRepository(
        mergeRequestsRepositoryImpl: MergeRequestsRepositoryImpl
    ): MergeRequestsRepository
}