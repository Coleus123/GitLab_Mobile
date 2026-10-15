package com.example.project.viewmodel

import android.util.Log
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project.dto.*
import com.example.project.remoteDataSource.FakeRemoteDataSource
import com.example.project.remoteDataSource.RemoteDataSource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

/**
 * Загружает и хранит данные с GitLab
 */
class GitViewModel : ViewModel() {
    private val remoteDataSource: RemoteDataSource = FakeRemoteDataSource()

    var projects: List<ProjectDto> = emptyList()
        private set
    var user: UserDto? = null
        private set
    var project: ProjectDto? = null
        private set
    var files: List<FileDto> = emptyList()
        private set
    var commits: List<CommitDto> = emptyList()
        private set
    var mergeRequests: List<MergeRequestDto> = emptyList()
        private set
    var issues: List<IssueDto> = emptyList()
        private set
    var pipelines: List<PipelineDto> = emptyList()
        private set
    var jobs: List<JobDto> = emptyList()
        private set
    var fileContent: FileContentDto? = null
        private set

    fun loadProjects() {
        launch(
            onError = { Log.e(LOG_TAG, "Не удалось загрузить проекты") },
        ) {
            projects = remoteDataSource.getProjects()
            Log.d(LOG_TAG, "Проекты загружены")
        }
    }

    fun loadUser(userId: Long) {
        launch(
            onError = { Log.e(LOG_TAG, "Не удалось загрузить пользователя $userId") }
        ) {
            user = remoteDataSource.getUser(userId)
            Log.d(LOG_TAG, "Пользователь $userId загружен")
        }
    }

    fun loadProject(projectId: Long) {
        launch(
            onError = { Log.e(LOG_TAG, "Не удалось загрузить проект $projectId") }
        ) {
            project = remoteDataSource.getProject(projectId)
            Log.d(LOG_TAG, "Проект $projectId загружен")
        }
    }

    fun loadFiles(projectId: Long, ref: String) {
        launch(
            onError = {
                Log.e(
                    LOG_TAG, "Не удалось загрузить файлы проекта," +
                            " Id проекта - $projectId, ветка - $ref"
                )
            }
        ) {
            files = remoteDataSource.getFiles(projectId, ref)
            Log.d(LOG_TAG, "Файлы загружены Id проекта - $projectId, ветка - $ref")
        }
    }

    fun loadFileContent(projectId: Long, filePath: String, ref: String) {
        launch(
            onError = {
                Log.e(
                    LOG_TAG, "Не удалось загрузить содержимое файла," +
                            " Id проекта - $projectId, путь - $filePath, ветка - $ref"
                )
            }
        ) {
            fileContent = remoteDataSource.getFileContent(projectId, filePath, ref)
            Log.d(
                LOG_TAG, "Содержимое файла загружено Id проекта - $projectId," +
                        " путь - $filePath, ветка - $ref"
            )
        }
    }

    fun loadCommits(projectId: Long) {
        launch(
            onError = {
                Log.e(
                    LOG_TAG, "Не удалось загрузить коммиты," +
                            " Id проекта - $projectId"
                )
            }
        ) {
            commits = remoteDataSource.getCommits(projectId)
            Log.d(LOG_TAG, "Коммиты загружены Id проекта - $projectId")
        }
    }

    fun loadMergeRequests(projectId: Long) {
        launch(
            onError = {
                Log.e(
                    LOG_TAG, "Не удалось загрузить merge requests," +
                            " Id проекта - $projectId"
                )
            }
        ) {
            mergeRequests = remoteDataSource.getMergeRequests(projectId)
            Log.d(LOG_TAG, "Merge requests загружены Id проекта - $projectId")
        }
    }

    fun loadIssues(projectId: Long) {
        launch(
            onError = {
                Log.e(
                    LOG_TAG, "Не удалось загрузить issues," +
                            " Id проекта - $projectId"
                )
            }
        ) {
            issues = remoteDataSource.getIssues(projectId)
            Log.d(LOG_TAG, "Issues загружены Id проекта - $projectId")
        }
    }

    fun loadPipelines(projectId: Long) {
        launch(
            onError = {
                Log.e(
                    LOG_TAG, "Не удалось загрузить pipelines," +
                            " Id проекта - $projectId"
                )
            }
        ) {
            pipelines = remoteDataSource.getPipelines(projectId)
            Log.d(LOG_TAG, "Pipelines загружены Id проекта - $projectId")
        }
    }

    fun loadJobs(projectId: Long, pipelineId: Long) {
        launch(
            onError = {
                Log.e(
                    LOG_TAG, "Не удалось загрузить jobs," +
                            " Id проекта - $projectId, Id пайплайна - $pipelineId"
                )
            }
        ) {
            jobs = remoteDataSource.getJobs(projectId, pipelineId)
            Log.d(
                LOG_TAG, "Jobs загружены Id проекта - $projectId," +
                        " Id пайплайна - $pipelineId"
            )
        }
    }

    /**
     * Загружает проект, его файлы, коммиты, merge requests, issues, pipelines
     */
    fun onProjectScreenOpened(projectId: Long, ref: String) {
        Log.d(LOG_TAG, "Открытие экрана проекта, Id проекта - $projectId, ветка - $ref")
        loadProject(projectId)
        loadFiles(projectId, ref)
        loadCommits(projectId)
        loadMergeRequests(projectId)
        loadIssues(projectId)
        loadPipelines(projectId)
    }

    /**
     * Загружает файлы и коммиты новой ветки
     */
    fun onBranchChanged(projectId: Long, ref: String) {
        Log.d(LOG_TAG, "Смена ветки, Id проекта - $projectId, новая ветка - $ref")
        loadFiles(projectId, ref)
        loadCommits(projectId)
    }

    companion object {
        private const val LOG_TAG = "GitViewModel"
    }
}

fun CoroutineScope.launchSafe(
    context: CoroutineContext = EmptyCoroutineContext,
    onError: (Throwable) -> Unit = {},
    blockFinally: () -> Unit = {},
    block: suspend CoroutineScope.() -> Unit
): Job {
    return launch(context) {
        try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            onError(e)
        } finally {
            blockFinally()
        }
    }
}

fun ViewModel.launch(
    context: CoroutineContext = EmptyCoroutineContext,
    onError: (Throwable) -> Unit = {},
    blockFinally: () -> Unit = {},
    block: suspend CoroutineScope.() -> Unit
): Job {
    return viewModelScope.launchSafe(
        context = context + DefaultExceptionHandlerHolder.defaultHandler,
        onError = onError,
        block = block,
        blockFinally = blockFinally
    )
}

object DefaultExceptionHandlerHolder {
    val defaultHandler = CoroutineExceptionHandler { _, throwable ->
        Log.e("ViewModel", "Произошло исключение", throwable)
    }
}