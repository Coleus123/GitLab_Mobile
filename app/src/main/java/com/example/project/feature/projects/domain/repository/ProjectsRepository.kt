package com.example.project.feature.projects.domain.repository

import com.example.project.feature.projects.domain.entity.ProjectEntity

interface ProjectsRepository {
    suspend fun getProjects(): List<ProjectEntity>
}