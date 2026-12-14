package com.example.project.feature.mergerequest.di

import android.content.Context
import androidx.room.Room
import com.example.project.core.network.ApiProvider
import com.example.project.feature.mergerequest.data.datasource.local.MergeRequestDao
import com.example.project.feature.mergerequest.data.datasource.local.MergeRequestDatabase
import com.example.project.feature.mergerequest.data.datasource.remote.MergeRequestApi
import dagger.Module
import dagger.Provides

@Module
class MergeRequestProvidesModule {
    @Provides
    fun providesMergeRequestApi(apiProvider: ApiProvider): MergeRequestApi =
        apiProvider.createApi(MergeRequestApi::class.java)

    @Provides
    fun provideMergeRequestDatabase(
        context: Context
    ): MergeRequestDatabase =
        Room.databaseBuilder(context, MergeRequestDatabase::class.java, "merge_request.db")
            .build()

    @Provides
    fun provideMergeRequestDao(db: MergeRequestDatabase): MergeRequestDao =
        db.mergeRequestDao()
}