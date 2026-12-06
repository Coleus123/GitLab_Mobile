package com.example.project.feature.user.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.project.feature.user.domain.repository.UserRepository
import com.example.project.feature.user.presentation.viewmodel.UserViewModel
import javax.inject.Inject

@Suppress("UNCHECKED_CAST")
class UserViewModelFactory @Inject constructor(
    private val repository: UserRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        assert(modelClass == UserViewModel::class.java)
        return UserViewModel(repository) as T
    }
}