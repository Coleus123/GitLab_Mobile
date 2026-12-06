package com.example.project.feature.project.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project.feature.project.domain.repository.ProjectRepository
import com.example.project.feature.project.presentation.viewmodel.ProjectViewModel
import javax.inject.Inject

@Suppress("UNCHECKED_CAST")
class ProjectViewModelFactory @Inject constructor(
    private val repository: ProjectRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        assert(modelClass == ProjectViewModel::class.java)
        return ProjectViewModel(repository) as T
    }
}