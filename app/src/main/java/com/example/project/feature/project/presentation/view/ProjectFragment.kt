package com.example.project.feature.project.presentation.view

import android.content.Context
import android.os.Bundle
import android.view.View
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
import androidx.navigation.fragment.findNavController
import androidx.navigation.toRoute
import com.example.project.R
import com.example.project.app.navigation.AppRoutes
import com.example.project.app.ui.App
import com.example.project.core.di.viewmodel.ViewModelFactory
import com.example.project.core.presentation.BaseFragment
import com.example.project.feature.project.presentation.model.ProjectStatisticsUiModel
import com.example.project.feature.project.presentation.model.ProjectUiAction
import com.example.project.feature.project.presentation.model.ProjectUiEffect
import com.example.project.feature.project.presentation.model.ProjectUiState
import com.example.project.feature.project.presentation.viewmodel.ProjectViewModel
import javax.inject.Inject


class ProjectFragment : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    private var projectId: Long? = null
    private val viewModel: ProjectViewModel by viewModels { viewModelFactory }
    override fun onAttach(context: Context) {
        super.onAttach(context)
        requireNotNull((requireActivity().application as App).appComponent)
            .projectComponent()
            .create()
            .inject(this)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        projectId = findNavController()
            .getBackStackEntry<AppRoutes.Project>()
            .toRoute<AppRoutes.Project>()
            .projectId
    }
    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()
        LaunchedEffect(projectId) {
            viewModel.onAction(ProjectUiAction.LoadProject(requireNotNull(projectId)))
        }
        LaunchedEffect(state.effect) {
            when (state.effect) {
                ProjectUiEffect.NavigateToMergeRequests -> {
                    val projectId = projectId ?: return@LaunchedEffect
                    findNavController().navigate(
                        AppRoutes.MergeRequests(projectId)
                    )
                }
                null -> return@LaunchedEffect
            }
            viewModel.onAction(ProjectUiAction.EffectHandled)
        }
        ProjectScreen(
            state = state,
            onAction = viewModel::onAction
        )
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
                LabeledValue(label = stringResource(R.string.project_stars), value = state.starCount.toString())
            }
        }
        if (!state.lastActivityAt.isNullOrBlank()) {
            item {
                LabeledValue(label = stringResource(R.string.project_last_activity), value = state.lastActivityAt)
            }
        }
        state.statistics?.let { stats ->
            item {
                LabeledValue(label = stringResource(R.string.project_commits), value = stats.commitCount.toString())
            }
        }
        item {
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.project_actions),
                style = MaterialTheme.typography.titleMedium
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onAction(ProjectUiAction.OnMergeRequestsClicked) }
                ) { Text(stringResource(R.string.merge_requests)) }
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
            name = stringResource(R.string.preview_project_title),
            pathWithNamespace = stringResource(R.string.preview_path_with_namespace),
            description = stringResource(R.string.preview_description),
            visibility = stringResource(R.string.preview_visibility),
            starCount = stringResource(R.string.preview_star_count).toInt(),
            lastActivityAt = stringResource(R.string.preview_date),
            statistics = ProjectStatisticsUiModel(
                commitCount = stringResource(R.string.preview_commit_count).toInt()
            ),
        )
    )
}