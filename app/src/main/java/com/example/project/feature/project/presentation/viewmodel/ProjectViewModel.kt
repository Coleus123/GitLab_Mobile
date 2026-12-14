package com.example.project.feature.project.presentation.viewmodel

import android.util.Log
import com.example.project.core.presentation.BaseViewModel
import com.example.project.core.presentation.launch
import com.example.project.feature.project.domain.repository.ProjectRepository
import com.example.project.feature.project.presentation.mapper.toUiModel
import com.example.project.feature.project.presentation.model.ProjectReducer.effectHandled
import com.example.project.feature.project.presentation.model.ProjectReducer.failed
import com.example.project.feature.project.presentation.model.ProjectReducer.finishLoad
import com.example.project.feature.project.presentation.model.ProjectReducer.navigateToMergeRequests
import com.example.project.feature.project.presentation.model.ProjectReducer.startLoad
import com.example.project.feature.project.presentation.model.ProjectUiAction
import com.example.project.feature.project.presentation.model.ProjectUiState
import javax.inject.Inject

class ProjectViewModel @Inject constructor(
    private val remoteDataSource: ProjectRepository
) : BaseViewModel<ProjectUiState, ProjectUiAction>(ProjectUiState()) {

    override fun onAction(action: ProjectUiAction){
        when(action) {
            ProjectUiAction.OnMergeRequestsClicked -> onMergeRequestsClicked()
            ProjectUiAction.EffectHandled -> effectHandled()
            is ProjectUiAction.LoadProject -> loadProject(action.projectId)
        }
    }

    private fun loadProject(projectId: Long) {
        if (state.value.isLoading || state.value.name.isNotEmpty()) {
            return
        }
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить проект"
                Log.e(LOG_TAG, "$errorMessage $projectId")
                updateState { failed("Не удалось загрузить проект") }
            },
        ) {
            loading()
            val project = remoteDataSource.getProject(projectId).toUiModel()
            loaded(project)
            Log.d(LOG_TAG, "Проект $projectId загружен")
        }
    }

    private fun loaded(projectUiState: ProjectUiState){
        updateState { finishLoad(projectUiState) }
    }
    private fun loading(){
        updateState { startLoad() }
    }

    private fun onMergeRequestsClicked(){
        updateState { navigateToMergeRequests() }
    }

    private fun effectHandled(){
        updateState { effectHandled() }
    }
    companion object {
        private const val LOG_TAG = "ProjectViewModel"
    }
}