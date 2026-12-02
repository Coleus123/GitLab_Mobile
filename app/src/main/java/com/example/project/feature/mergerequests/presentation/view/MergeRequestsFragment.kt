package com.example.project.feature.mergerequests.presentation.view

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project.core.BaseFragment
import com.example.project.feature.mergerequests.data.datasource.local.FakeMergeRequestsDao
import com.example.project.feature.mergerequests.data.datasource.remote.FakeMergeRequestsRemoteDataSource
import com.example.project.feature.mergerequests.data.repositoryimpl.MergeRequestsRepositoryImpl
import com.example.project.feature.mergerequests.di.MergeRequestsViewModelFactory
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsEffect
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiAction
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiState
import com.example.project.feature.mergerequests.presentation.viewmodel.MergeRequestsViewModel

class MergeRequestsFragment(private val projecId: Long) : BaseFragment() {

    private val viewModel: MergeRequestsViewModel by viewModels() {
        MergeRequestsViewModelFactory(
            MergeRequestsRepositoryImpl(
                FakeMergeRequestsRemoteDataSource(),
                FakeMergeRequestsDao(),
            )
        )
    }
    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(projecId) {
            when(val effect = state.effect){
                MergeRequestsEffect.NavigateToMergeRequest -> {}
                null -> return@LaunchedEffect
            }
        }

        MergeRequestsScreen(state, viewModel::onAction)
    }
}

@Composable
private fun MergeRequestsScreen(
    state: MergeRequestsUiState,
    onAction : (MergeRequestsUiAction) -> Unit = {},
){}