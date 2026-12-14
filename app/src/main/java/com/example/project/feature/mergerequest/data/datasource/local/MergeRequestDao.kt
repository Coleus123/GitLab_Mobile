package com.example.project.feature.mergerequest.data.datasource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.project.feature.mergerequest.data.model.local.MergeRequestDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestInfoDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestLabelDbModel
import com.example.project.feature.mergerequest.data.model.local.MergeRequestUserDbModel

@Dao
interface MergeRequestDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInfo(info: MergeRequestInfoDbModel)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<MergeRequestUserDbModel>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLabels(labels: List<MergeRequestLabelDbModel>)

    @Transaction
    suspend fun saveMergeRequest(mergeRequestDb: MergeRequestDbModel) {
        insertInfo(mergeRequestDb.info)
        insertUsers(mergeRequestDb.users)
        insertLabels(mergeRequestDb.labels)
    }

    @Transaction
    @Query("SELECT * FROM merge_requests WHERE projectId = :projectId AND iid = :iid")
    suspend fun getByProjectAndIid(projectId: Long, iid: Long): MergeRequestDbModel?
}