package com.example.project.feature.project.di

import android.content.Context
import androidx.room.Room
import com.example.project.core.network.ApiProvider
import com.example.project.feature.project.data.datasource.local.ProjectDao
import com.example.project.feature.project.data.datasource.local.ProjectDatabase
import com.example.project.feature.project.data.datasource.remote.ProjectApi
import dagger.Module
import dagger.Provides

@Module
class ProjectProvidesModule {
    @Provides
    fun provideProjectApi(apiProvider: ApiProvider): ProjectApi =
        apiProvider.createApi(ProjectApi::class.java)

    @Provides
    fun provideProjectDatabase(context: Context): ProjectDatabase =
        Room.databaseBuilder(
            context,
            ProjectDatabase::class.java,
            "project.db"
        ).build()

    @Provides
    fun provideProjectDao(db: ProjectDatabase): ProjectDao =
        db.projectDao()
}