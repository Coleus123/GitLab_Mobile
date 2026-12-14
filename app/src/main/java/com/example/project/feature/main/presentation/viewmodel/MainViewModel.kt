package com.example.project.feature.main.presentation.viewmodel

import com.example.project.core.presentation.BaseViewModel
import com.example.project.feature.main.presentation.model.MainReducer.effectHandled
import com.example.project.feature.main.presentation.model.MainReducer.navigateToMergeRequests
import com.example.project.feature.main.presentation.model.MainReducer.navigateToProfile
import com.example.project.feature.main.presentation.model.MainReducer.navigateToProjects
import com.example.project.feature.main.presentation.model.MainUiAction
import com.example.project.feature.main.presentation.model.MainUiState
import javax.inject.Inject


class MainViewModel @Inject constructor(
) : BaseViewModel<MainUiState, MainUiAction>(MainUiState()) {

    override fun onAction(action: MainUiAction) {
        when (action) {
            is MainUiAction.OnProjectsClicked -> onProjectsClicked()
            is MainUiAction.OnProfileClicked -> onProfileClicked()
            is MainUiAction.OnMergeRequestsClicked -> onMergeRequestsClicked()
            is MainUiAction.EffectHandled -> effectHandled()
        }
    }

    private fun onMergeRequestsClicked() {
        updateState { navigateToMergeRequests() }
    }

    private fun onProjectsClicked() {
        updateState { navigateToProjects() }
    }

    private fun onProfileClicked() {
        updateState { navigateToProfile() }
    }

    private fun effectHandled() {
        updateState { effectHandled() }
    }
}