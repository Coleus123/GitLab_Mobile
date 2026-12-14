package com.example.project.feature.mergerequest.data.model.local

import androidx.room.Embedded
import androidx.room.Relation

data class MergeRequestDbModel(
    @Embedded val info: MergeRequestInfoDbModel,
    @Relation(parentColumn = "id", entityColumn = "mergeRequestId") val users: List<MergeRequestUserDbModel>,
    @Relation(parentColumn = "id", entityColumn = "mergeRequestId") val labels: List<MergeRequestLabelDbModel>
)