package com.example.project.feature.mergerequest.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.mergerequest.data.datasource.remote.RemoteMergeRequestDataSource
import com.example.project.feature.mergerequest.data.datasource.remote.RemoteMergeRequestDataSourceImpl
import com.example.project.feature.mergerequest.data.repositoryImpl.MergeRequestRepositoryImpl
import com.example.project.feature.mergerequest.domain.repository.MergeRequestRepository
import com.example.project.feature.mergerequest.presentation.viewmodel.MergeRequestViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface MergeRequestBindsModule {

    @Binds
    fun bindsMergeRequestRepository(
        mergeRequestRepository: MergeRequestRepositoryImpl
    ): MergeRequestRepository

    @Binds
    fun bindsRemoteMergeRequestDataSource(
        remoteMergeRequestDataSource: RemoteMergeRequestDataSourceImpl
    ): RemoteMergeRequestDataSource


    @Binds
    @IntoMap
    @ViewModelKey(MergeRequestViewModel::class)
    fun bindsMergeRequestViewModel(mergeRequestViewModel: MergeRequestViewModel): ViewModel
}