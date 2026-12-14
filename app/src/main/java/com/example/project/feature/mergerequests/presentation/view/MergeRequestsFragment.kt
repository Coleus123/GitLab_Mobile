package com.example.project.feature.mergerequests.presentation.view

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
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
import com.example.project.feature.mergerequests.presentation.model.MergeRequestUiModel
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsEffect
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiAction
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiState
import com.example.project.feature.mergerequests.presentation.viewmodel.MergeRequestsViewModel
import javax.inject.Inject

class MergeRequestsFragment: BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    private val viewModel: MergeRequestsViewModel by viewModels { viewModelFactory }
    private var projectId : Long? = null
    override fun onAttach(context: Context) {
        super.onAttach(context)
        val appComponent = requireNotNull((requireActivity().application as App).appComponent)
        appComponent.mergeRequestsComponent()
            .create()
            .inject(this)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        projectId = findNavController()
            .getBackStackEntry<AppRoutes.MergeRequests>()
            .toRoute<AppRoutes.MergeRequests>()
            .projectId
    }
    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()
        LaunchedEffect(projectId) {
            viewModel.onAction(MergeRequestsUiAction.LoadMergeRequests(projectId))
        }
        LaunchedEffect(state.effect) {
            when (val effect = state.effect) {
                is MergeRequestsEffect.NavigateToMergeRequest -> {
                    findNavController().navigate(
                        AppRoutes.MergeRequest(
                            projectId = effect.projectId,
                            mergeRequestIid = effect.mergeRequestIid,
                        )
                    )
                }
                null -> return@LaunchedEffect
            }
            viewModel.onAction(MergeRequestsUiAction.EffectHandled)
        }

        MergeRequestsScreen(state, viewModel::onAction)
    }
}

@Composable
private fun MergeRequestsScreen(
    state: MergeRequestsUiState,
    onAction: (MergeRequestsUiAction) -> Unit = {}
) {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        when {
            state.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            !state.error.isNullOrEmpty() -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        stringResource(R.string.error, state.error)
                    )
                }
            }

            state.mergeRequests.isNotEmpty() -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentPadding = PaddingValues(10.dp)
                ) {
                    items(
                        items = state.mergeRequests,
                        key = { it.id }
                    ) { mergeRequest ->
                        MergeRequestRow(
                            mergeRequest = mergeRequest,
                            onClick = {
                                onAction(
                                    MergeRequestsUiAction.OnMergeRequestClicked(
                                        projectId = mergeRequest.projectId,
                                        mergeRequestIid = mergeRequest.iid,
                                    )
                                )
                            }
                        )
                    }
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        stringResource(R.string.merge_requests_not_found)
                    )
                }
            }
        }
    }
}

@Composable
private fun MergeRequestRow(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    mergeRequest: MergeRequestUiModel
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .padding(6.dp)
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(mergeRequest.title)

                Text(
                    "${mergeRequest.sourceBranch} → ${mergeRequest.targetBranch}"
                )
                Text(mergeRequest.state)
            }
        }
    }
}