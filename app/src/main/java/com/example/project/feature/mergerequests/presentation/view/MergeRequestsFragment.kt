package com.example.project.feature.mergerequests.presentation.view

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project.app.App
import com.example.project.core.BaseFragment
import com.example.project.feature.mergerequests.di.MergeRequestsViewModelFactory
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsEffect
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiAction
import com.example.project.feature.mergerequests.presentation.model.MergeRequestsUiState
import com.example.project.feature.mergerequests.presentation.viewmodel.MergeRequestsViewModel
import javax.inject.Inject

class MergeRequestsFragment(private val projecId: Long) : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: MergeRequestsViewModelFactory
    private val viewModel: MergeRequestsViewModel by viewModels { viewModelFactory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        val appComponent = requireNotNull((requireActivity().application as App).appComponent)
        appComponent.mergeRequestsComponent()
            .create()
            .inject(this)

    }
    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(state.effect) {
            when(state.effect){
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