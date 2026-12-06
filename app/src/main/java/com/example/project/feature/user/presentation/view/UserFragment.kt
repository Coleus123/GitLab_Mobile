package com.example.project.feature.user.presentation.view

import android.content.Context
import android.os.Bundle
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import com.example.project.R
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project.app.App
import com.example.project.core.BaseFragment
import com.example.project.feature.user.data.datasource.local.FakeUserDao
import com.example.project.feature.user.data.datasource.remote.FakeUserRemoteDataSource
import com.example.project.feature.user.data.repositoryimpl.UserRepositoryImpl
import com.example.project.feature.user.di.UserViewModelFactory
import com.example.project.feature.user.presentation.model.UserUiAction
import com.example.project.feature.user.presentation.model.UserUiState
import com.example.project.feature.user.presentation.viewmodel.UserViewModel
import javax.inject.Inject

class UserFragment(private val userId: Long) : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: UserViewModelFactory

    private val viewModel: UserViewModel by viewModels { viewModelFactory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (requireActivity().application as App).userComponent.inject(this)
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(userId) {
            viewModel.onAction(UserUiAction.LoadUser(userId = userId))
        }

        UserProfileScreen(state = state)
    }
}

@Composable
private fun UserProfileScreen(
    state: UserUiState,
) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.TopStart
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                !state.error.isNullOrEmpty() -> {
                    Text(
                        stringResource(
                            R.string.error,
                            state.error
                        )
                    )
                }

                state.userName.isNotEmpty() -> {
                    Column(
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.Top
                    ) {
                        Text(
                            text = state.name,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = stringResource(
                                R.string.user_name,
                                state.userName
                            ),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                else -> {
                    Text(text = stringResource(R.string.user_not_found))
                }
            }
        }
    }
}

@Preview
@Composable
private fun UserProfilePreview() {
    UserProfileScreen(
        state = UserUiState(
            name = stringResource(R.string.preview_user_name),
            userName = stringResource(R.string.preview_username),
            isLoading = false
        )
    )
}

@Preview
@Composable
private fun UserProfileLoadingPreview() {
    UserProfileScreen(
        state = UserUiState(
            name = stringResource(R.string.preview_user_name),
            userName = stringResource(R.string.preview_username),
            isLoading = true
        )
    )
}

@Preview
@Composable
private fun UserProfileNotFoundPreview() {
    UserProfileScreen(
        state = UserUiState(
            name = "",
            userName = "",
            isLoading = false
        )
    )
}

@Preview
@Composable
private fun UserProfileErrorPreview() {
    UserProfileScreen(
        state = UserUiState(
            name = stringResource(R.string.preview_user_name),
            userName = stringResource(R.string.preview_username),
            isLoading = false,
            error = stringResource(R.string.preview_error),
        )
    )
}