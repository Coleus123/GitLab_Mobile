package com.example.project.feature.project.presentation.viewmodel

import android.util.Log
import com.example.project.core.BaseViewModel
import com.example.project.core.launch
import com.example.project.feature.project.domain.repository.ProjectRepository
import com.example.project.feature.project.presentation.mapper.toUiModel
import com.example.project.feature.project.presentation.model.ProjectReducer.effectHandled
import com.example.project.feature.project.presentation.model.ProjectReducer.failed
import com.example.project.feature.project.presentation.model.ProjectReducer.finishLoad
import com.example.project.feature.project.presentation.model.ProjectReducer.navigateToFiles
import com.example.project.feature.project.presentation.model.ProjectReducer.navigateToIssues
import com.example.project.feature.project.presentation.model.ProjectReducer.navigateToMergeRequests
import com.example.project.feature.project.presentation.model.ProjectReducer.navigateToPipelines
import com.example.project.feature.project.presentation.model.ProjectReducer.startLoad
import com.example.project.feature.project.presentation.model.ProjectUiAction
import com.example.project.feature.project.presentation.model.ProjectUiState

class ProjectViewModel(private val remoteDataSource: ProjectRepository)
    : BaseViewModel<ProjectUiState, ProjectUiAction>(ProjectUiState()) {

    override fun onAction(action: ProjectUiAction){
        when(action) {
            ProjectUiAction.OnFilesClicked -> onFilesClicked()
            ProjectUiAction.OnMergeRequestsClicked -> onMergeRequestsClicked()
            ProjectUiAction.OnIssuesClicked -> onIssuesClicked()
            ProjectUiAction.OnPipelinesClicked -> onPipelinesClicked()
            ProjectUiAction.EffectHandled -> effectHandled()
            is ProjectUiAction.LoadProject -> loadProject(action.projectId)
        }
    }

    private fun loadProject(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить проект"
                Log.e(LOG_TAG, "$errorMessage $projectId")
                updateState { failed("Не удалось загрузить проект") }
            },
        ) {
            updateState { startLoad() }
            val project = remoteDataSource.getProject(projectId).toUiModel()
            updateState { finishLoad(project) }
            Log.d(LOG_TAG, "Проект $projectId загружен")
        }
    }

    private fun onFilesClicked(){
        updateState { navigateToFiles() }
    }

    private fun onMergeRequestsClicked(){
        updateState { navigateToMergeRequests() }
    }

    private fun onIssuesClicked(){
        updateState{ navigateToIssues() }
    }

    private fun onPipelinesClicked(){
        updateState { navigateToPipelines() }
    }

    private fun effectHandled(){
        updateState { effectHandled() }
    }
    companion object {
        private const val LOG_TAG = "ProjectViewModel"
    }
}