package com.example.project.feature.mergerequests.di

import android.content.Context
import androidx.room.Room
import com.example.project.feature.mergerequests.data.datasource.local.MergeRequestDatabase


object MergeRequestsDatabaseProvider {
    @Volatile
    private var instance: MergeRequestDatabase? = null

    fun get(context: Context): MergeRequestDatabase =
        instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                MergeRequestDatabase::class.java,
                "merge_requests.db"
            ).build().also { instance = it }
        }
}