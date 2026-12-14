package com.example.project.feature.main.presentation.view

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project.R
import com.example.project.app.navigation.AppRoutes
import com.example.project.app.ui.MainActivity
import com.example.project.core.di.viewmodel.ViewModelFactory
import com.example.project.core.presentation.BaseFragment
import com.example.project.feature.main.presentation.model.MainUiAction
import com.example.project.feature.main.presentation.model.MainUiEffect
import com.example.project.feature.main.presentation.viewmodel.MainViewModel
import javax.inject.Inject

class MainFragment : BaseFragment() {
    @Inject
    lateinit var mainViewModelFactory: ViewModelFactory
    private val viewModel: MainViewModel by viewModels { mainViewModelFactory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        requireNotNull((requireActivity() as MainActivity).activityComponent)
            .mainComponent()
            .create()
            .inject(this)
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(state.effect) {
            when (val effect = state.effect) {
                is MainUiEffect.NavigateToProjects -> {
                    appNavigator.navigate(AppRoutes.Main.projects())
                }
                is MainUiEffect.NavigateToProfile -> {
                    appNavigator.navigate(AppRoutes.Main.user())
                }
                is MainUiEffect.NavigateToMergeRequests -> {
                    appNavigator.navigate(AppRoutes.Main.mergeRequests())
                }
                null -> return@LaunchedEffect
            }
            viewModel.onAction(MainUiAction.EffectHandled)
        }

        MainScreen(viewModel::onAction)
    }
}

@Composable
private fun MainScreen(
    onAction: (MainUiAction) -> Unit = {},
) {
    Scaffold { innerPaddings ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPaddings)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            NavigationCard(
                title = stringResource(R.string.main_projects),
                onClick = { onAction(MainUiAction.OnProjectsClicked) }
            )
            NavigationCard(
                title = stringResource(R.string.main_merge_requests),
                onClick = {onAction(MainUiAction.OnMergeRequestsClicked)}
            )
            NavigationCard(
                title = stringResource(R.string.main_profile),
                onClick = { onAction(MainUiAction.OnProfileClicked) }
            )
        }
    }
}

@Composable
private fun NavigationCard(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(onClick = onClick, modifier = modifier.fillMaxWidth()) {
        ListItem(
            headlineContent = { Text(title) },
            trailingContent = {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null
                )
            }
        )
    }
}

@Preview
@Composable
private fun MainScreenPreview() {
    MainScreen {}
}