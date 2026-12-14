package com.example.project.feature.login.data.repositoryimpl

import com.example.project.core.network.ApiConfig
import com.example.project.core.network.ApiConfigRepository
import com.example.project.core.network.ApiProvider
import com.example.project.feature.login.data.datasource.remote.LoginRemoteDataSource
import com.example.project.feature.login.domain.repository.LoginRepository
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor(
    private val remoteDataSource: LoginRemoteDataSource,
    private val apiConfigRepository: ApiConfigRepository,
    private val apiProvider: ApiProvider
) : LoginRepository {
    override suspend fun login(serverUrl: String, token: String) {
        val serverUrl = "$serverUrl/api/v4/"
        val config = ApiConfig(baseUrl = serverUrl, apiToken = token)
        apiProvider.initialize(config)
        try {
            remoteDataSource.checkAuth()
            apiConfigRepository.saveConfig(config)
        } catch (e: Exception) {
            apiProvider.clear()
            throw e
        }
    }
}