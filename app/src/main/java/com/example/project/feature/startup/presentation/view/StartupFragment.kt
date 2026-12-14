
package com.example.project.feature.startup.presentation.view

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.fragment.findNavController
import com.example.project.app.navigation.AppRoutes
import com.example.project.app.ui.App
import com.example.project.core.di.viewmodel.ViewModelFactory
import com.example.project.core.presentation.BaseFragment
import com.example.project.feature.startup.presentation.model.StartupUiAction
import com.example.project.feature.startup.presentation.model.StartupUiEffect
import com.example.project.feature.startup.presentation.viewmodel.StartupViewModel
import javax.inject.Inject

class StartupFragment : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    private val viewModel: StartupViewModel by viewModels {
        viewModelFactory
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        val appComponent = requireNotNull(
            (requireActivity().application as App).appComponent
        )
        appComponent.startupComponent()
            .create()
            .inject(this)
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()
        LaunchedEffect(Unit) {
            viewModel.onAction(StartupUiAction.CheckConfig)
        }
        LaunchedEffect(state.effect) {
            when (state.effect) {
                StartupUiEffect.NavigateToAuth -> {
                    findNavController().navigate(AppRoutes.AuthGraph) {
                        popUpTo<AppRoutes.Startup> {
                            inclusive = true
                        }
                    }
                }
                StartupUiEffect.NavigateToMain -> {
                    findNavController().navigate(AppRoutes.MainGraph) {
                        popUpTo<AppRoutes.Startup> {
                            inclusive = true
                        }
                    }
                }
                null -> return@LaunchedEffect
            }
        }
        StartupScreen()
    }
}

@Composable
private fun StartupScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}
