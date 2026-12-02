package com.example.project.feature.project.presentation.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project.R
import com.example.project.core.BaseFragment
import com.example.project.feature.mergerequests.data.datasource.remote.FakeMergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.repositoryimpl.MergeRequestsRepositoryImpl
import com.example.project.feature.mergerequests.di.MergeRequestsViewModelFactory
import com.example.project.feature.project.data.datasource.remote.FakeProjectRemoteDataSource
import com.example.project.feature.project.data.repositoryimpl.ProjectRepositoryImpl
import com.example.project.feature.project.di.ProjectDatabaseFactory
import com.example.project.feature.project.di.ProjectViewModelFactory
import com.example.project.feature.project.presentation.model.ProjectStatisticsUiModel
import com.example.project.feature.project.presentation.model.ProjectUiAction
import com.example.project.feature.project.presentation.model.ProjectUiEffect
import com.example.project.feature.project.presentation.model.ProjectUiState
import com.example.project.feature.project.presentation.viewmodel.ProjectViewModel
import com.example.project.feature.projects.data.datasource.remote.FakeProjectsRemoteDataSource
import com.example.project.feature.projects.di.ProjectsDatabaseProvider
import com.example.project.feature.projects.di.ProjectsViewModelFactory
import kotlin.getValue

class ProjectFragment(
    private val projectId: Long,
    private val onNavigateToFiles: () -> Unit,
    private val onNavigateToMergeRequests: () -> Unit,
    private val onNavigateToIssues: () -> Unit,
    private val onNavigateToPipelines: () -> Unit,
) : BaseFragment() {

    private val viewModel: ProjectViewModel by viewModels {
        val dao = ProjectDatabaseFactory
            .get(requireContext())
            .projectDao()

        ProjectViewModelFactory(
            ProjectRepositoryImpl(
                remoteDataSource = FakeProjectRemoteDataSource(),
                localDataSource = dao,
            )
        )
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(projectId) {
            viewModel.onAction(ProjectUiAction.LoadProject(projectId))
        }

        LaunchedEffect(state.effect) {
            when (state.effect) {
                ProjectUiEffect.NavigateToFiles -> onNavigateToFiles()
                ProjectUiEffect.NavigateToMergeRequests -> onNavigateToMergeRequests()
                ProjectUiEffect.NavigateToIssues -> onNavigateToIssues()
                ProjectUiEffect.NavigateToPipelines -> onNavigateToPipelines()
                null -> return@LaunchedEffect
            }
            viewModel.onAction(ProjectUiAction.EffectHandled)
        }

        ProjectScreen(state = state, onAction = viewModel::onAction)
    }
}

@Composable
private fun ProjectScreen(
    state: ProjectUiState,
    onAction: (ProjectUiAction) -> Unit = {}
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        when {
            state.isLoading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            !state.error.isNullOrBlank() -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.error, state.error))
                }
            }

            state.name.isNotEmpty() -> {
                ProjectContent(state = state, onAction = onAction)
            }

            else -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.project_not_found))
                }
            }
        }
    }
}

@Composable
private fun ProjectContent(
    state: ProjectUiState,
    onAction: (ProjectUiAction) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = state.name,
                style = MaterialTheme.typography.headlineSmall
            )
        }

        if (state.pathWithNamespace.isNotEmpty()) {
            item {
                Text(
                    text = state.pathWithNamespace,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        if (!state.description.isNullOrBlank()) {
            item {
                Text(
                    text = state.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                if (!state.visibility.isNullOrBlank()) {
                    LabeledValue(
                        label = stringResource(R.string.project_visibility),
                        value = state.visibility,
                    )
                }
                LabeledValue(label = "Stars", value = state.starCount.toString())
            }
        }

        if (!state.lastActivityAt.isNullOrBlank()) {
            item {
                LabeledValue(label = "Last activity", value = state.lastActivityAt)
            }
        }

        state.statistics?.let { stats ->
            item {
                LabeledValue(label = "Commits", value = stats.commitCount.toString())
            }
        }

        item {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Actions",
                style = MaterialTheme.typography.titleMedium
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onAction(ProjectUiAction.OnFilesClicked) }
                ) { Text("Files") }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onAction(ProjectUiAction.OnMergeRequestsClicked) }
                ) { Text("Merge requests") }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onAction(ProjectUiAction.OnIssuesClicked) }
                ) { Text("Issues") }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onAction(ProjectUiAction.OnPipelinesClicked) }
                ) { Text("Pipelines") }
            }
        }
    }
}

@Composable
private fun LabeledValue(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
private fun ProjectScreenPreview() {
    ProjectScreen(
        state = ProjectUiState(
            name = "My Project",
            pathWithNamespace = "user/my-project",
            description = "Demo",
            visibility = "public",
            starCount = 42,
            lastActivityAt = "2026-11-29",
            statistics = ProjectStatisticsUiModel(commitCount = 128),
        )
    )
}