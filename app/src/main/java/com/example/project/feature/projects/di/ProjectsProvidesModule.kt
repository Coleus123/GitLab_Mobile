package com.example.project.feature.projects.di

import android.content.Context
import androidx.room.Room
import com.example.project.core.network.ApiProvider
import com.example.project.feature.projects.data.datasource.local.ProjectsDao
import com.example.project.feature.projects.data.datasource.local.ProjectsDatabase
import com.example.project.feature.projects.data.datasource.remote.ProjectsApi
import dagger.Module
import dagger.Provides

@Module
object ProjectsProvidesModule {

    @Provides
    fun providesProjectsApi(apiProvider: ApiProvider): ProjectsApi =
        apiProvider.createApi(ProjectsApi::class.java)

    @Provides
    fun providesProjectsDatabase(context: Context): ProjectsDatabase =
        Room.databaseBuilder(
            context,
            ProjectsDatabase::class.java,
            "projects.db"
        ).build()

    @Provides
    fun providesProjectsDao(db: ProjectsDatabase): ProjectsDao =
        db.projectsDao()
}