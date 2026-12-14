package com.example.project.feature.mergerequest.data.datasource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.project.feature.mergerequest.data.model.local.MergeRequestInfoDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestLabelDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestUserDbModel

@Database(
    entities = [
        MergeRequestInfoDbModel::class,
        MergeRequestUserDbModel::class,
        MergeRequestLabelDbModel::class
    ],
    version = 1,
)
abstract class MergeRequestDatabase : RoomDatabase() {
    abstract fun mergeRequestDao(): MergeRequestDao
}