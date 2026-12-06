package com.example.project.feature.projects.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project.feature.projects.domain.repository.ProjectsRepository
import com.example.project.feature.projects.presentation.viewmodel.ProjectsViewModel
import javax.inject.Inject

@Suppress("UNCHECKED_CAST")
class ProjectsViewModelFactory @Inject constructor(
    private val repository: ProjectsRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        assert(modelClass == ProjectsViewModel::class.java)
        return ProjectsViewModel(repository) as T
    }
}