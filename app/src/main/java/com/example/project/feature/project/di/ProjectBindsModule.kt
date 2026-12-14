package com.example.project.feature.project.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.project.data.datasource.remote.ProjectRemoteDataSource
import com.example.project.feature.project.data.datasource.remote.ProjectRemoteDataSourceImpl
import com.example.project.feature.project.data.repositoryimpl.ProjectRepositoryImpl
import com.example.project.feature.project.domain.repository.ProjectRepository
import com.example.project.feature.project.presentation.viewmodel.ProjectViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface ProjectBindsModule {

    @Binds
    fun bindProjectRemoteDataSource(
        projectRemoteDataSource: ProjectRemoteDataSourceImpl
    ): ProjectRemoteDataSource

    @Binds
    fun bindProjectRepository(
        projectRepositoryImpl: ProjectRepositoryImpl
    ): ProjectRepository

    @Binds
    @IntoMap
    @ViewModelKey(ProjectViewModel::class)
    fun bindsProjectViewModel(projectViewModel: ProjectViewModel): ViewModel
}