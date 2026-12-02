package com.example.project.feature.mergerequests.presentation.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project.core.BaseFragment
import com.example.project.feature.mergerequests.data.datasource.remote.FakeMergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.repositoryimpl.MergeRequestsRepositoryImpl
import com.example.project.feature.mergerequests.di.MergeRequestsDatabaseProvider
import com.example.project.feature.mergerequests.di.MergeRequestsViewModelFactory
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsEffect
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiAction
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiState
import com.example.project.feature.mergerequests.presentation.viewmodel.MergeRequestsViewModel
import kotlin.getValue

class MergeRequestsFragment(
    private val projectId : Long
) : BaseFragment() {
    private val viewModel: MergeRequestsViewModel by viewModels {
        val dao = MergeRequestsDatabaseProvider
            .get(requireContext())
            .mergeRequestsDao()

        MergeRequestsViewModelFactory(
            MergeRequestsRepositoryImpl(
                remoteDataSource = FakeMergeRequestsRemoteDataSource(),
                localDataSource = dao,
            )
        )
    }
    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(projectId){
            viewModel.onAction(MergeRequestsUiAction.LoadMergeRequests(projectId))
        }

        LaunchedEffect(state.effect) {
            when(val effect = state.effect){
                MergeRequestsEffect.NavigateToMergeRequest -> {}
                null -> return@LaunchedEffect
            }
        }

        MergeRequestsScreen(state, viewModel::onAction)
    }
}

@Composable
fun MergeRequestsScreen(
    state : MergeRequestsUiState,
    onAction : (MergeRequestsUiAction) -> Unit = {}
){

}