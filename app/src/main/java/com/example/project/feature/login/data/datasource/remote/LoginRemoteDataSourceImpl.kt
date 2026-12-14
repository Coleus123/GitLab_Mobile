package com.example.project.feature.login.data.datasource.remote

import com.example.project.core.network.ApiProvider
import javax.inject.Inject

class LoginRemoteDataSourceImpl @Inject constructor(
    private val apiProvider: ApiProvider,
) : LoginRemoteDataSource {
    override suspend fun checkAuth() {
        val loginApi = apiProvider.createApi(LoginApi::class.java)
        val response = loginApi.getUser()
        if (!response.isSuccessful) {
            throw Exception(response.errorBody()?.string() ?: "Неизвестная ошибка")
        }
    }
}