package com.example.project.feature.project.data.datasource.local

import com.example.project.feature.project.data.model.local.ProjectDbModel
import javax.inject.Inject

class FakeProjectDao @Inject constructor(): ProjectDao {
    private var data: ProjectDbModel? = null
    override suspend fun getProjectById(id: Long): ProjectDbModel? {
        return data
    }

    override suspend fun insertProject(project: ProjectDbModel) {
        data = project
    }
}