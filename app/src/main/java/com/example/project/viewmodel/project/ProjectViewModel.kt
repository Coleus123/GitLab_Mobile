package com.example.project.viewmodel.project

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

class ProjectViewModel : ViewModel() {
    private val remoteDataSource: RemoteDataSource = FakeRemoteDataSource()
    private val mutableState = MutableStateFlow(ProjectUiState())
    val state: StateFlow<ProjectUiState> = mutableState.asStateFlow()
    private val mutableEvents = MutableSharedFlow<ProjectUiEvent>()
    val events: SharedFlow<ProjectUiEvent> = mutableEvents.asSharedFlow()

    fun loadProject(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить проект $projectId"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectUiEvent.Error(errorMessage))
            },
            blockFinally = { finishLoad() },
        ) {
            startLoad()
            val project = remoteDataSource.getProject(projectId)
            mutableState.update { it.copy(project = project) }
            Log.d(LOG_TAG, "Проект $projectId загружен")
        }
    }

    fun loadFiles(projectId: Long, ref: String) {
        launch(
            onError = {
                val errorMessage =
                    "Не удалось загрузить файлы проекта, Id проекта - $projectId, ветка - $ref"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectUiEvent.Error(errorMessage))
            },
            blockFinally = { finishLoad() },
        ) {
            startLoad()
            val files = remoteDataSource.getFiles(projectId, ref)
            mutableState.update { it.copy(files = files) }
            Log.d(LOG_TAG, "Файлы загружены Id проекта - $projectId, ветка - $ref")
        }
    }

    fun loadFileContent(projectId: Long, filePath: String, ref: String) {
        launch(
            onError = {
                val errorMessage =
                    "Не удалось загрузить содержимое файла, Id проекта - $projectId, путь - $filePath, ветка - $ref"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectUiEvent.Error(errorMessage))
            },
            blockFinally = { finishLoad() },
        ) {
            startLoad()
            val fileContent = remoteDataSource.getFileContent(projectId, filePath, ref)
            mutableState.update { it.copy(fileContent = fileContent) }
            Log.d(
                LOG_TAG,
                "Содержимое файла загружено Id проекта - $projectId, путь - $filePath, ветка - $ref"
            )
        }
    }

    fun loadCommits(projectId: Long) {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить коммиты, Id проекта - $projectId"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectUiEvent.Error(errorMessage))
            },
            blockFinally = { finishLoad() },
        ) {
            startLoad()
            val commits = remoteDataSource.getCommits(projectId)
            mutableState.update { it.copy(commits = commits) }
            Log.d(LOG_TAG, "Коммиты загружены Id проекта - $projectId")
        }
    }

    fun onBranchChanged(projectId: Long, ref: String) {
        Log.d(LOG_TAG, "Смена ветки, Id проекта - $projectId, новая ветка - $ref")
        loadFiles(projectId, ref)
        loadCommits(projectId)
    }

    private fun startLoad() {
        mutableState.update { it.copy(activeLoads = it.activeLoads + 1) }
    }

    private fun finishLoad() {
        mutableState.update { it.copy(activeLoads = (it.activeLoads - 1).coerceAtLeast(0)) }
    }

    companion object {
        private const val LOG_TAG = "ProjectViewModel"
    }
}
