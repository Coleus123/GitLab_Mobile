package com.example.project.feature.mergerequests.di

import android.content.Context
import androidx.room.Room
import com.example.project.core.network.ApiProvider
import com.example.project.feature.mergerequests.data.datasource.local.MergeRequestsDao
import com.example.project.feature.mergerequests.data.datasource.local.MergeRequestsDatabase
import com.example.project.feature.mergerequests.data.datasource.remote.MergeRequestsApi
import dagger.Module
import dagger.Provides

@Module
class MergeRequestsProvidesModule {
    @Provides
    fun provideMergeRequestsApi(apiProvider: ApiProvider): MergeRequestsApi =
        apiProvider.createApi(MergeRequestsApi::class.java)

    @Provides
    fun provideMergeRequestsDao(db: MergeRequestsDatabase): MergeRequestsDao =
        db.mergeRequestsDao()

    @Provides
    fun provideMergeRequestsDatabase(
         context: Context
    ): MergeRequestsDatabase =
        Room.databaseBuilder(context, MergeRequestsDatabase::class.java, "merge_requests.db")
            .build()
}