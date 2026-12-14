package com.example.project.feature.projects.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.projects.data.datasource.remote.ProjectsRemoteDataSource
import com.example.project.feature.projects.data.datasource.remote.ProjectsRemoteDataSourceImpl
import com.example.project.feature.projects.data.repositoryimpl.ProjectsRepositoryImpl
import com.example.project.feature.projects.domain.repository.ProjectsRepository
import com.example.project.feature.projects.presentation.viewmodel.ProjectsViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface ProjectsBindsModule {


    @Binds
    fun bindProjectsRemoteDataSource(
        projectsRemoteDataSource: ProjectsRemoteDataSourceImpl
    ): ProjectsRemoteDataSource

    @Binds
    fun bindProjectsRepository(
        projectsRepositoryImpl: ProjectsRepositoryImpl
    ): ProjectsRepository

    @Binds
    @IntoMap
    @ViewModelKey(ProjectsViewModel::class)
    fun bindsProjectsViewModel(projectsViewModel: ProjectsViewModel): ViewModel
}