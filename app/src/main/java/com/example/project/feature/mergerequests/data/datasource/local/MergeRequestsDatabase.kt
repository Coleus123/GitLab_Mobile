package com.example.project.feature.mergerequests.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.project.feature.mergerequests.data.model.local.MergeRequestDbModel

@Database(entities = [MergeRequestDbModel::class], version = 1)
abstract class MergeRequestsDatabase : RoomDatabase() {
    abstract fun mergeRequestsDao(): MergeRequestsDao
}