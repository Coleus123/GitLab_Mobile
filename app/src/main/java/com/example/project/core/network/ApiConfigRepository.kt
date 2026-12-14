package com.example.project.core.network

interface ApiConfigRepository {

    suspend fun saveConfig(config: ApiConfig)

    suspend fun getConfig(): ApiConfig?

    suspend fun clearConfig()
}