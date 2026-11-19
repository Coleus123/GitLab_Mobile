package com.example.project.viewmodel.projects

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

class ProjectsViewModel : ViewModel() {
    private val remoteDataSource: RemoteDataSource = FakeRemoteDataSource()
    private val mutableState = MutableStateFlow(ProjectsUiState())
    val state: StateFlow<ProjectsUiState> = mutableState.asStateFlow()
    private val mutableEvents = MutableSharedFlow<ProjectsUiEvent>()
    val events: SharedFlow<ProjectsUiEvent> = mutableEvents.asSharedFlow()

    fun loadProjects() {
        launch(
            onError = {
                val errorMessage = "Не удалось загрузить проекты"
                Log.e(LOG_TAG, errorMessage)
                mutableEvents.emit(ProjectsUiEvent.Error(errorMessage))
            },
            blockFinally = {
                mutableState.update { it.copy(isLoading = false) }
            },
        ) {
            mutableState.update { it.copy(isLoading = true) }
            val projects = remoteDataSource.getProjects()
            mutableState.update { it.copy(projects = projects) }
            Log.d(LOG_TAG, "Проекты загружены")
        }
    }

    companion object {
        private const val LOG_TAG = "ProjectsViewModel"
    }
}
