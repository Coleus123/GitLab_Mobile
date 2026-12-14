package com.example.project.feature.login.data.datasource.remote

interface LoginRemoteDataSource {
    suspend fun checkAuth()
}