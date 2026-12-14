package com.example.project.feature.projects.presentation.view

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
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
import com.example.project.R
import com.example.project.app.navigation.AppRoutes
import com.example.project.app.ui.App
import com.example.project.core.di.viewmodel.ViewModelFactory
import com.example.project.core.presentation.BaseFragment
import com.example.project.feature.projects.presentation.model.ProjectUiModel
import com.example.project.feature.projects.presentation.model.ProjectsUiAction
import com.example.project.feature.projects.presentation.model.ProjectsUiEffect
import com.example.project.feature.projects.presentation.model.ProjectsUiState
import com.example.project.feature.projects.presentation.viewmodel.ProjectsViewModel
import javax.inject.Inject

class ProjectsFragment : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    private val viewModel: ProjectsViewModel by viewModels { viewModelFactory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        val appComponent = requireNotNull((requireActivity().application as App).appComponent)
        appComponent.projectsComponent()
            .create()
            .inject(this)
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(Unit) {
            viewModel.onAction(ProjectsUiAction.LoadProjects)
        }

        LaunchedEffect(state.effect) {
            when (val effect = state.effect) {
                is ProjectsUiEffect.NavigateToProject -> {
                    findNavController().navigate(AppRoutes.Project(effect.projectId))
                    viewModel.onAction(ProjectsUiAction.EffectHandled)
                }

                null -> return@LaunchedEffect
            }
        }
        ProjectsScreen(state, viewModel::onAction)
    }
}

@Composable
private fun ProjectsScreen(
    state: ProjectsUiState,
    onAction: (ProjectsUiAction) -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator()
                }

                !state.error.isNullOrEmpty() -> {
                    Text(stringResource(R.string.error, state.error))
                }

                state.projects.isNotEmpty() -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(10.dp)
                    ) {
                        items(
                            items = state.projects,
                            key = { it.id }
                        ) { project ->
                            ProjectRow(
                                project = project,
                                onClick = { onAction(ProjectsUiAction.OnProjectClicked(project.id)) },
                            )
                        }
                    }
                }

                else -> {
                    Text(stringResource(R.string.projects_not_found))
                }
            }
        }
    }
}

@Composable
private fun ProjectRow(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    project: ProjectUiModel,
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .padding(6.dp)
            .fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f),
            ) {
                Text(
                    project.title
                )
                Text(
                    project.description ?: ""
                )
            }
        }
    }
}

@Preview
@Composable
private fun ProjectsRowPreview() {
    ProjectRow(
        project = ProjectUiModel(
            id = 1,
            title = stringResource(R.string.preview_project_title),
            description = stringResource(R.string.preview_project_subtitle),
        ),
        onClick = {},
    )
}

@Preview
@Composable
private fun ProjectsScreenPreview() {
    ProjectsScreen(
        state = ProjectsUiState(
            projects = listOf(
                ProjectUiModel(
                    id = 1,
                    title = stringResource(R.string.preview_project_title),
                    description = stringResource(R.string.preview_project_subtitle)
                ),
                ProjectUiModel(
                    id = 2,
                    title = stringResource(R.string.preview_long_project_title),
                    description = stringResource(R.string.preview_long_project_subtitle)
                )
            )
        )
    )
}

@Preview
@Composable
private fun ProjectsScreenLoadingPreview() {
    ProjectsScreen(
        state = ProjectsUiState(
            isLoading = true
        )
    )
}

@Preview
@Composable
private fun ProjectsScreenErrorPreview() {
    ProjectsScreen(
        state = ProjectsUiState(
            error = stringResource(R.string.preview_error)
        )
    )
}

@Preview
@Composable
private fun ProjectsScreenNotFoundPreview() {
    ProjectsScreen(
        state = ProjectsUiState()
    )
}