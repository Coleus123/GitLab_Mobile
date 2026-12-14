package com.example.project.feature.mergerequests.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.mergerequests.data.datasource.remote.MergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.datasource.remote.MergeRequestsRemoteDataSourceImpl
import com.example.project.feature.mergerequests.data.repositoryimpl.MergeRequestsRepositoryImpl
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository
import com.example.project.feature.mergerequests.presentation.viewmodel.MergeRequestsViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface MergeRequestsBindsModule {

    @Binds
    fun bindMergeRequestsRemoteDataSource(
        mergeRequestsRemoteDataSource: MergeRequestsRemoteDataSourceImpl
    ): MergeRequestsRemoteDataSource


    @Binds
    fun bindMergeRequestsRepository(
        mergeRequestsRepositoryImpl: MergeRequestsRepositoryImpl
    ): MergeRequestsRepository

    @Binds
    @IntoMap
    @ViewModelKey(MergeRequestsViewModel::class)
    fun bindsMergeRequestsViewModel(mergeRequestsViewModel: MergeRequestsViewModel): ViewModel
}