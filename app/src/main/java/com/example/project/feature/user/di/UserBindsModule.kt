package com.example.project.feature.user.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.user.data.datasource.remote.UserRemoteDataSource
import com.example.project.feature.user.data.datasource.remote.UserRemoteDataSourceImpl
import com.example.project.feature.user.data.repositoryimpl.UserRepositoryImpl
import com.example.project.feature.user.domain.repository.UserRepository
import com.example.project.feature.user.presentation.viewmodel.UserViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface UserBindsModule {

    @Binds
    fun bindUserRemoteDataSource(
        userRemoteDataSource: UserRemoteDataSourceImpl
    ): UserRemoteDataSource

    @Binds
    fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository

    @Binds
    @IntoMap
    @ViewModelKey(UserViewModel::class)
    fun bindsUserViewModel(userViewModel: UserViewModel): ViewModel
}