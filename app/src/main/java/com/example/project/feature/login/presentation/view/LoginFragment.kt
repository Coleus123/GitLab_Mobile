package com.example.project.feature.login.presentation.view

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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
import com.example.project.feature.login.presentation.model.LoginUiAction
import com.example.project.feature.login.presentation.model.LoginUiEffect
import com.example.project.feature.login.presentation.model.LoginUiState
import com.example.project.feature.login.presentation.viewmodel.LoginViewModel
import javax.inject.Inject

class LoginFragment : BaseFragment() {
    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    private val viewModel: LoginViewModel by viewModels { viewModelFactory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        requireNotNull((requireActivity().application as App).appComponent)
            .loginComponent()
            .create()
            .inject(this)
    }
    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(state.effect) {
            when (state.effect) {
                LoginUiEffect.NavigateToMain -> {
                    findNavController().navigate(AppRoutes.MainGraph){
                        popUpTo(AppRoutes.AuthGraph){
                            inclusive = true
                        }
                    }
                }
                null -> return@LaunchedEffect
            }
            viewModel.effectHandled()
        }

        LoginScreen(state = state, onAction = viewModel::onAction)
    }
}

@Composable
private fun LoginScreen(
    state: LoginUiState,
    onAction: (LoginUiAction) -> Unit = {}
) {
    Scaffold() { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(modifier = Modifier
                .padding(horizontal = 50.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = state.loginUiModel.serverUrl,
                    onValueChange = { onAction(LoginUiAction.OnServerUrlChanged(it)) },
                    label = { Text(stringResource(R.string.login_server_url)) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !state.isLoading
                )

                OutlinedTextField(
                    value = state.loginUiModel.token,
                    onValueChange = { onAction(LoginUiAction.OnTokenChanged(it)) },
                    label = { Text(stringResource(R.string.login_token)) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !state.isLoading
                )
                if (state.error != null) {
                    Text(
                        text = stringResource(R.string.login_error),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Button(onClick = { onAction(LoginUiAction.OnLoginClicked) }) {
                    Text(
                        text = stringResource(R.string.login_button_text)
                    )
                }
            }
        }

    }
}

@Preview
@Composable
fun LoginScreenPreview(){
    LoginScreen(state =
        LoginUiState()
    )
}