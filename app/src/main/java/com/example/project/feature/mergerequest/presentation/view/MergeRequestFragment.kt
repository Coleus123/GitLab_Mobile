package com.example.project.feature.mergerequest.presentation.view

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.toRoute
import coil3.compose.AsyncImage
import com.example.project.R
import com.example.project.app.navigation.AppRoutes
import com.example.project.app.ui.App
import com.example.project.core.di.viewmodel.ViewModelFactory
import com.example.project.core.presentation.BaseFragment
import com.example.project.feature.mergerequest.presentation.model.MergeRequestUiAction
import com.example.project.feature.mergerequest.presentation.model.MergeRequestUiModel
import com.example.project.feature.mergerequest.presentation.model.MergeRequestUiState
import com.example.project.feature.mergerequest.presentation.model.UserUiModel
import com.example.project.feature.mergerequest.presentation.viewmodel.MergeRequestViewModel
import javax.inject.Inject

class MergeRequestFragment : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    private val viewModel: MergeRequestViewModel by viewModels { viewModelFactory }
    private var projectId: Long? = null
    private var mergeRequestIid: Long? = null
    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()
        LaunchedEffect(projectId, mergeRequestIid) {
            viewModel.onAction(
                MergeRequestUiAction.LoadMergeRequest(
                    projectId = requireNotNull(projectId),
                    mergeRequestIid = requireNotNull(mergeRequestIid),
                )
            )
        }
        MergeRequestScreen(state = state)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val route = findNavController()
            .getBackStackEntry<AppRoutes.MergeRequest>()
            .toRoute<AppRoutes.MergeRequest>()
        projectId = route.projectId
        mergeRequestIid = route.mergeRequestIid
    }
    override fun onAttach(context: Context) {
        super.onAttach(context)
        requireNotNull((requireActivity().application as App).appComponent)
            .mergeRequestComponent()
            .create()
            .inject(this)
    }
}

@Composable
private fun MergeRequestScreen(state: MergeRequestUiState) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when {
                state.isLoading -> CircularProgressIndicator()
                !state.error.isNullOrEmpty() -> Text(stringResource(R.string.error, state.error))
                state.mergeRequest != null -> MergeRequestContent(state.mergeRequest)
                else -> Text(stringResource(R.string.merge_request_not_found))
            }
        }
    }
}

@Composable
private fun MergeRequestContent(mergeRequest: MergeRequestUiModel) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = stringResource(
                    R.string.merge_request_title,
                    mergeRequest.iid,
                    mergeRequest.title
                ),
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = if (mergeRequest.isDraft) {
                    stringResource(R.string.merge_request_state_draft, mergeRequest.state)
                } else {
                    stringResource(R.string.merge_request_state, mergeRequest.state)
                },
                color = MaterialTheme.colorScheme.primary
            )
        }
        item {
            Text(
                stringResource(R.string.merge_request_description),
                style = MaterialTheme.typography.titleMedium
            )
            Text(mergeRequest.description ?: stringResource(R.string.merge_request_no_description))
        }
        item {
            Text(
                stringResource(R.string.branches),
                style = MaterialTheme.typography.titleMedium
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(mergeRequest.sourceBranch)
                Icon(Icons.Default.ArrowForward, contentDescription = null)
                Text(mergeRequest.targetBranch)
            }
        }
        item {
            Text(
                stringResource(R.string.merge_request_author),
                style = MaterialTheme.typography.titleMedium
            )
            UserItem(mergeRequest.author)
        }
        item {
            Text(
                stringResource(R.string.merge_request_assignees),
                style = MaterialTheme.typography.titleMedium
            )
            if (mergeRequest.assignees.isEmpty()) {
                Text(stringResource(R.string.merge_request_no_assignees))
            } else {
                mergeRequest.assignees.forEach { UserItem(it) }
            }
        }
        item {
            Text(
                stringResource(R.string.merge_request_reviewers),
                style = MaterialTheme.typography.titleMedium
            )
            if (mergeRequest.reviewers.isEmpty()) {
                Text(stringResource(R.string.merge_request_no_reviewers))
            } else {
                mergeRequest.reviewers.forEach { UserItem(it) }
            }
        }
        item {
            Text(
                stringResource(R.string.merge_request_labels),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                mergeRequest.labels.joinToString()
                    .ifEmpty { stringResource(R.string.merge_request_no_labels) }
            )
        }

        item {
            Text(
                stringResource(R.string.merge_request_merge_info),
                style = MaterialTheme.typography.titleMedium
            )
            InfoRow(
                stringResource(R.string.merge_request_merge_status),
                mergeRequest.detailedMergeStatus
                    ?: mergeRequest.mergeStatus
                    ?: stringResource(R.string.merge_request_unknown)
            )
            InfoRow(
                stringResource(R.string.merge_request_conflicts),
                mergeRequest.hasConflicts?.toString()
                    ?: stringResource(R.string.merge_request_unknown)
            )
            InfoRow(
                stringResource(R.string.merge_request_merged_at),
                mergeRequest.mergedAt ?: stringResource(R.string.merge_request_no_merged)
            )
            InfoRow(
                stringResource(R.string.merge_request_closed_at),
                mergeRequest.closedAt ?: stringResource(R.string.merge_request_no_closed)
            )
        }
        item {
            Text(
                stringResource(R.string.merge_request_activity),
                style = MaterialTheme.typography.titleMedium
            )
            InfoRow(
                stringResource(R.string.merge_request_comments),
                mergeRequest.userNotesCount.toString()
            )
            InfoRow(
                stringResource(R.string.merge_request_upvotes),
                mergeRequest.upvotes.toString()
            )
            InfoRow(
                stringResource(R.string.merge_request_downvotes),
                mergeRequest.downvotes.toString()
            )
            InfoRow(
                stringResource(R.string.merge_request_created),
                mergeRequest.createdAt
            )
            InfoRow(
                stringResource(R.string.merge_request_updated),
                mergeRequest.updatedAt
            )
        }
    }
}

@Composable
private fun UserItem(user: UserUiModel) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        AsyncImage(
            model = user.avatarUrl,
            contentDescription = user.name,
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
        )
        Column {
            Text(user.name)
            Text(
                stringResource(R.string.merge_request_user_username, user.username),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun InfoRow(title: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value)
    }
}

@Preview
@Composable
private fun MergeRequestScreenPreview() {
    MergeRequestScreen(
        state = MergeRequestUiState(
            mergeRequest = MergeRequestUiModel(
                id = 1L,
                iid = 1L,
                projectId = 1L,
                title = stringResource(R.string.preview_merge_request_title),
                description = stringResource(R.string.preview_merge_request_description),
                state = stringResource(R.string.preview_merge_request_state),
                createdAt = stringResource(R.string.preview_merge_request_date),
                updatedAt = stringResource(R.string.preview_merge_request_date),
                mergedAt = null,
                closedAt = null,
                targetBranch = stringResource(R.string.preview_merge_request_target_branch),
                sourceBranch = stringResource(R.string.preview_merge_request_source_branch),
                author = UserUiModel(
                    id = 1L,
                    username = stringResource(R.string.preview_merge_request_author_username),
                    name = stringResource(R.string.preview_merge_request_author_name),
                    avatarUrl = null
                ),
                assignees = listOf(
                    UserUiModel(
                        id = 2L,
                        username = stringResource(R.string.preview_merge_request_assignee_username),
                        name = stringResource(R.string.preview_merge_request_assignee_name),
                        avatarUrl = null
                    ),
                    UserUiModel(
                        id = 3L,
                        username = stringResource(R.string.preview_merge_request_assignee_username),
                        name = stringResource(R.string.preview_merge_request_assignee_name),
                        avatarUrl = null
                    )
                ),
                reviewers = listOf(
                    UserUiModel(
                        id = 3L,
                        username = stringResource(R.string.preview_merge_request_reviewer_username),
                        name = stringResource(R.string.preview_merge_request_reviewer_name),
                        avatarUrl = null
                    )
                ),
                labels = listOf(
                    stringResource(R.string.preview_merge_request_label_1),
                    stringResource(R.string.preview_merge_request_label_2),
                    stringResource(R.string.preview_merge_request_label_3)
                ),
                webUrl = stringResource(R.string.preview_merge_request_web_url),
                isDraft = false,
                mergeStatus = stringResource(R.string.preview_merge_request_merge_status),
                detailedMergeStatus = stringResource(R.string.preview_merge_request_detailed_status),
                hasConflicts = false,
                userNotesCount = 5,
                upvotes = 3,
                downvotes = 0
            )
        )
    )
}