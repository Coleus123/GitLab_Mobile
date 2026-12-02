package com.example.project.feature.mergerequests.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project.feature.mergerequests.domain.repository.MergeRequestsRepository
import com.example.project.feature.mergerequests.presentation.viewmodel.MergeRequestsViewModel
import com.example.project.feature.projects.domain.repository.ProjectsRepository
import com.example.project.feature.projects.presentation.viewmodel.ProjectsViewModel

@Suppress("UNCHECKED_CAST")
class MergeRequestsViewModelFactory(
    private val repository: MergeRequestsRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        assert(modelClass == MergeRequestsViewModel::class.java)
        return MergeRequestsViewModel(repository) as T
    }
}