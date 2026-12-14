package com.example.project.feature.user.data.datasource.remote
import com.example.project.feature.user.data.model.remote.UserDto
import javax.inject.Inject

class UserRemoteDataSourceImpl @Inject constructor(val api: UserApi) : UserRemoteDataSource {
    override suspend fun getUser(): UserDto {
        return api.getCurrentUser()
    }
}