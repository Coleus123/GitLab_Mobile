package com.example.project.feature.project.domain.repository

import com.example.project.feature.project.domain.entity.ProjectEntity

interface ProjectRepository {
    suspend fun getProject(projectId: Long): ProjectEntity
}