package com.example.project.feature.mergerequests.data.datasource.local

import com.example.project.feature.mergerequests.data.model.local.MergeRequestDbModel
import javax.inject.Inject

class FakeMergeRequestsDao @Inject constructor() : MergeRequestDao {
    private val data = mutableListOf<MergeRequestDbModel>()
    override suspend fun getMergeRequests(): List<MergeRequestDbModel> {
        return listOf(
            MergeRequestDbModel(
                id = 1,
                iid = 1,
                title = "title",
                state = "state",
                sourceBranch = "source_branch",
                targetBranch = "target_branch",
            )
        )
    }

    override suspend fun insertMergeRequests(requests: List<MergeRequestDbModel>) {
        data.addAll(requests)
    }

}