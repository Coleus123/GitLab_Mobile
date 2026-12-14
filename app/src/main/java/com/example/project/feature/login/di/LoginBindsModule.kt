package com.example.project.feature.login.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.login.data.datasource.remote.LoginRemoteDataSource
import com.example.project.feature.login.data.datasource.remote.LoginRemoteDataSourceImpl
import com.example.project.feature.login.data.repositoryimpl.LoginRepositoryImpl
import com.example.project.feature.login.domain.repository.LoginRepository
import com.example.project.feature.login.presentation.viewmodel.LoginViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface LoginBindsModule {

    @Binds
    fun bindLoginRemoteDataSource(
        fakeLoginRemoteDataSource: LoginRemoteDataSourceImpl
    ): LoginRemoteDataSource

    @Binds
    fun bindLoginRepository(
        loginRepositoryImpl: LoginRepositoryImpl
    ): LoginRepository

    @Binds
    @IntoMap
    @ViewModelKey(LoginViewModel::class)
    fun bindsLoginViewModel(loginViewModel: LoginViewModel): ViewModel
}