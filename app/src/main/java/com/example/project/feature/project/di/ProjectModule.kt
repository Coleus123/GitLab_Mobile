package com.example.project.feature.project.di

import com.example.project.feature.project.data.datasource.local.FakeProjectDao
import com.example.project.feature.project.data.datasource.local.ProjectDao
import com.example.project.feature.project.data.datasource.remote.FakeProjectRemoteDataSource
import com.example.project.feature.project.data.datasource.remote.ProjectRemoteDataSource
import com.example.project.feature.project.data.repositoryimpl.ProjectRepositoryImpl
import com.example.project.feature.project.domain.repository.ProjectRepository
import dagger.Binds
import dagger.Module

@Module
interface ProjectModule {

    @Binds
    fun bindProjectRemoteDataSource(
        fakeProjectRemoteDataSource: FakeProjectRemoteDataSource
    ): ProjectRemoteDataSource

    @Binds
    fun bindProjectLocalDataSource(
        fakeProjectDao: FakeProjectDao
    ): ProjectDao

    @Binds
    fun bindProjectRepository(
        projectRepositoryImpl: ProjectRepositoryImpl
    ): ProjectRepository
}