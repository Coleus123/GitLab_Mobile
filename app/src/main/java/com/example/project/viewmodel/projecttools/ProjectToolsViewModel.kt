package com.example.project.viewmodel.projecttools

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.project.remoteDataSource.FakeRemoteDataSource
import com.example.project.remoteDataSource.RemoteDataSource
import com.example.project.viewmodel.tools.launch
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProjectToolsViewModel : ViewModel() {
    private val remoteDataSource: RemoteDataSource = FakeRemoteDataSource()
    private val mutableState = MutableStateFlow(ProjectToolsUiState())
    val state: StateFlow<ProjectToolsUiState> = mutableState.asStateFlow()
    private val mutableEvents = MutableSharedFlow<ProjectToolsUiEvent>()
    val events: SharedFlow<ProjectToolsUiEvent> = mutableEvents.asSharedFlow()

    fun loadIssues(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить issues, Id проекта - $projectId"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectToolsUiEvent.Error(errorMessage))
            },
            blockFinally = { finishLoad() },
        ) {
            startLoad()
            val issues = remoteDataSource.getIssues(projectId)
            mutableState.update { it.copy(issues = issues) }
            Log.d(LOG_TAG, "Issues загружены Id проекта - $projectId")
        }
    }

    fun loadPipelines(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить pipelines, Id проекта - $projectId"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectToolsUiEvent.Error(errorMessage))
            },
            blockFinally = { finishLoad() },
        ) {
            startLoad()
            val pipelines = remoteDataSource.getPipelines(projectId)
            mutableState.update { it.copy(pipelines = pipelines) }
            Log.d(LOG_TAG, "Pipelines загружены Id проекта - $projectId")
        }
    }

    fun loadJobs(projectId: Long, pipelineId: Long) {
        launch(
            onError = {
                val errorMessage =
                    "Не удалось загрузить jobs, Id проекта - $projectId, Id пайплайна - $pipelineId"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectToolsUiEvent.Error(errorMessage))
            },
            blockFinally = { finishLoad() },
        ) {
            startLoad()
            val jobs = remoteDataSource.getJobs(projectId, pipelineId)
            mutableState.update { it.copy(jobs = jobs) }
            Log.d(LOG_TAG, "Jobs загружены Id проекта - $projectId, Id пайплайна - $pipelineId")
        }
    }

    private fun startLoad() {
        mutableState.update { it.copy(activeLoads = it.activeLoads + 1) }
    }

    private fun finishLoad() {
        mutableState.update { it.copy(activeLoads = (it.activeLoads - 1).coerceAtLeast(0)) }
    }

    companion object {
        private const val LOG_TAG = "ProjectToolsViewModel"
    }
}
