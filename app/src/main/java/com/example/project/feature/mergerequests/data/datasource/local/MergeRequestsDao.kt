package com.example.project.feature.mergerequests.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.project.feature.mergerequests.data.model.local.MergeRequestDbModel

@Dao
interface MergeRequestDao {
    @Query("SELECT * FROM merge_requests")
    suspend fun getMergeRequests(id: Long): List<MergeRequestDbModel>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMergeRequests(requests: List<MergeRequestDbModel>)
}