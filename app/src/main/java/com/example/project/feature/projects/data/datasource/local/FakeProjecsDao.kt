package com.example.project.feature.projects.data.datasource.local
import com.example.project.feature.mergerequests.data.model.local.MergeRequestDbModel
import com.example.project.feature.projects.data.model.local.ProjectDbModel
import javax.inject.Inject

class FakeProjecsDao @Inject constructor() : ProjectsDao {
    private val data = mutableListOf<ProjectDbModel>()
    override suspend fun getProjects(): List<ProjectDbModel> {
        return data
    }

    override suspend fun insertProjects(projects: List<ProjectDbModel>) {
        data.addAll(projects)
    }

}