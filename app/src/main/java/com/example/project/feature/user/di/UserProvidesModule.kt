package com.example.project.feature.user.di

import android.content.Context
import androidx.room.Room
import com.example.project.core.network.ApiProvider
import com.example.project.feature.user.data.datasource.local.UserDao
import com.example.project.feature.user.data.datasource.local.UserDatabase
import com.example.project.feature.user.data.datasource.remote.UserApi
import dagger.Module
import dagger.Provides

@Module
class UserProvidesModule {
    @Provides
    fun provideUserApi(apiProvider: ApiProvider): UserApi =
        apiProvider.createApi(UserApi::class.java)

    @Provides
    fun provideUserDatabase(context: Context): UserDatabase =
        Room.databaseBuilder(
            context,
            UserDatabase::class.java,
            "user_database"
        ).build()

    @Provides
    fun provideUserDao(db: UserDatabase): UserDao = db.userDao()
}