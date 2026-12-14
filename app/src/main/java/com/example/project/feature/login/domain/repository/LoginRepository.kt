package com.example.project.feature.login.domain.repository


interface LoginRepository {
    suspend fun login(serverUrl: String, token: String)
}
