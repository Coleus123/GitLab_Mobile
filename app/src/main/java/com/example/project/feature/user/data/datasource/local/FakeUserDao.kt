package com.example.project.feature.user.data.datasource.local

import com.example.project.feature.user.data.model.local.UserDbModel
import javax.inject.Inject

class FakeUserDao @Inject constructor() : UserDao {
    private var data: UserDbModel? = null
    override suspend fun getUserById(id: Long): UserDbModel? {
        return data
    }

    override suspend fun insertUser(user: UserDbModel) {
        data = user
    }
}