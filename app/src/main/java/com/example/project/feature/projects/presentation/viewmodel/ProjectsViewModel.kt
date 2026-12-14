package com.example.project.feature.projects.presentation.viewmodel

import android.util.Log
import com.example.project.core.presentation.BaseViewModel
import com.example.project.core.presentation.launch
import com.example.project.feature.projects.domain.repository.ProjectsRepository
import com.example.project.feature.projects.presentation.mapper.toUiModels
import com.example.project.feature.projects.presentation.model.ProjectUiModel
import com.example.project.feature.projects.presentation.model.ProjectsReducer.effectHandled
import com.example.project.feature.projects.presentation.model.ProjectsReducer.failed
import com.example.project.feature.projects.presentation.model.ProjectsReducer.loaded
import com.example.project.feature.projects.presentation.model.ProjectsReducer.loading
import com.example.project.feature.projects.presentation.model.ProjectsReducer.navigateToProject
import com.example.project.feature.projects.presentation.model.ProjectsUiAction
import com.example.project.feature.projects.presentation.model.ProjectsUiState
import javax.inject.Inject

class ProjectsViewModel @Inject constructor(private val repository: ProjectsRepository) :
    BaseViewModel<ProjectsUiState, ProjectsUiAction>(ProjectsUiState()) {
    override fun onAction(action: ProjectsUiAction) {
        when (action) {
            is ProjectsUiAction.LoadProjects -> loadProjects()
            is ProjectsUiAction.OnProjectClicked -> onProjectClicked(action.id)
            ProjectsUiAction.EffectHandled -> effectHandled()
        }
    }

    private fun loadProjects() {
        if(state.value.isLoading || state.value.projects.isNotEmpty()){
            return
        }
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить проекты"
                Log.e(LOG_TAG, errorMessage)
                failed(errorMessage)
            },
        ) {
            loading()
            val projects = repository.getProjects().toUiModels()
            loaded(projects)
            Log.d(LOG_TAG, "Проекты загружены")
        }
    }

    private fun onProjectClicked(projectId: Long) {
        updateState { navigateToProject(projectId) }
    }

    private fun effectHandled(){
        updateState { effectHandled() }
    }

    private fun failed(errorMessage: String){
        updateState { failed(errorMessage) }
    }

    private fun loading(){
        updateState { loading() }
    }

    private fun loaded(projects : List<ProjectUiModel>){
        updateState { loaded(projects) }
    }
    companion object {
        private const val LOG_TAG = "ProjectsViewModel"
    }
}