package com.example.project.feature.projects.di

import com.example.project.feature.projects.data.datasource.local.FakeProjecsDao
import com.example.project.feature.projects.data.datasource.local.ProjectsDao
import com.example.project.feature.projects.data.datasource.remote.FakeProjectsRemoteDataSource
import com.example.project.feature.projects.data.datasource.remote.ProjectsRemoteDataSource
import com.example.project.feature.projects.data.repositoryimpl.ProjectsRepositoryImpl
import com.example.project.feature.projects.domain.repository.ProjectsRepository
import dagger.Binds
import dagger.Module

@Module
interface ProjectsModule {

    @Binds
    fun bindProjectsRemoteDataSource(
        fakeProjectsRemoteDataSource: FakeProjectsRemoteDataSource
    ): ProjectsRemoteDataSource

    @Binds
    fun bindProjectsLocalDataSource(
        fakeProjecsDao: FakeProjecsDao
    ): ProjectsDao

    @Binds
    fun bindProjectsRepository(
        projectsRepositoryImpl: ProjectsRepositoryImpl
    ): ProjectsRepository
}