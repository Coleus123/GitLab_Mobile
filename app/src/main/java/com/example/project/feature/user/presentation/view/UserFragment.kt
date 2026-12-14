package com.example.project.feature.user.presentation.view

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.SubcomposeAsyncImage
import com.example.project.R
import com.example.project.app.ui.App
import com.example.project.core.di.viewmodel.ViewModelFactory
import com.example.project.core.presentation.BaseFragment
import com.example.project.feature.user.presentation.model.UserUiAction
import com.example.project.feature.user.presentation.model.UserUiModel
import com.example.project.feature.user.presentation.model.UserUiState
import com.example.project.feature.user.presentation.viewmodel.UserViewModel
import javax.inject.Inject

class UserFragment : BaseFragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

    private val viewModel: UserViewModel by viewModels { viewModelFactory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        val appComponent = requireNotNull((requireActivity().application as App).appComponent)
        appComponent.userComponent()
            .create()
            .inject(this)
    }

    @Composable
    override fun Content() {
        val state by viewModel.state.collectAsStateWithLifecycle()

        LaunchedEffect(Unit) {
            viewModel.onAction(UserUiAction.LoadUser)
        }

        UserProfileScreen(state = state)
    }
}

@Composable
private fun UserProfileScreen(
    state: UserUiState,
) {
    Scaffold { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                state.isLoading && state.user == null -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                state.error != null && state.user == null -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(stringResource(R.string.error, state.error))
                    }
                }
                state.user != null -> {
                    UserContent(state.user)
                }
                else -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(stringResource(R.string.user_not_found))
                    }
                }
            }
        }
    }
}

@Composable
private fun UserContent(user: UserUiModel) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(user) { visible = true }
    var index = 0
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(400)) + slideInVertically(tween(400)) { it / 2 }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                UserAvatar(user.avatarUrl)
                Column {
                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(R.string.user_name, user.userName),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_desc), user.bio)
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_job_title), user.jobTitle)
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_organization), user.organization)
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_location), user.location)
        }
        StaggeredItem(index = index++, visible = visible) {
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                LabeledValue(
                    stringResource(R.string.user_followers),
                    user.followers.toString()
                )
                LabeledValue(
                    stringResource(R.string.user_following),
                    user.following.toString()
                )
            }
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_website), user.websiteUrl)
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_github), user.github)
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_linkedin), user.linkedin)
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_member_since), user.createdAt)
        }
        StaggeredItem(index = index++, visible = visible) {
            LabeledValue(stringResource(R.string.user_last_activity), user.lastActivityOn)
        }
    }
}

@Composable
private fun StaggeredItem(
    index: Int,
    visible: Boolean,
    content: @Composable () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300, delayMillis = index * 60)) +
                slideInVertically(tween(300, delayMillis = index * 60)) { it / 2 }
    ) {
        content()
    }
}

@Composable
private fun UserAvatar(avatarUrl: String?) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(avatarUrl) { visible = true }
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
    )
    SubcomposeAsyncImage(
        model = avatarUrl,
        contentDescription = null,
        modifier = Modifier
            .size(80.dp)
            .scale(scale)
            .clip(CircleShape),
        loading = {
            CircularProgressIndicator(
                modifier = Modifier.size(24.dp)
            )
        }
    )
}

@Composable
private fun LabeledValue(label: String, value: String?) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = if (value.isNullOrBlank()) stringResource(R.string.user_no_data) else value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview
@Composable
private fun UserProfilePreview() {
    UserProfileScreen(
        state = UserUiState(
            user = UserUiModel(
                id = 1L,
                name = stringResource(R.string.preview_user_name),
                userName = stringResource(R.string.preview_username),
                avatarUrl = null,
                bio = stringResource(R.string.preview_user_bio),
                location = stringResource(R.string.preview_user_location),
                organization = stringResource(R.string.preview_user_org),
                jobTitle = stringResource(R.string.preview_user_job),
                websiteUrl = stringResource(R.string.preview_user_website),
                github = stringResource(R.string.preview_user_github),
                linkedin = stringResource(R.string.preview_user_linkedin),
                followers = 100,
                following = 50,
                createdAt = stringResource(R.string.preview_user_date),
                lastActivityOn = stringResource(R.string.preview_user_date)
            ),
            isLoading = false
        )
    )
}

@Preview
@Composable
private fun UserProfileLoadingPreview() {
    UserProfileScreen(
        state = UserUiState(isLoading = true)
    )
}

@Preview
@Composable
private fun UserProfileNotFoundPreview() {
    UserProfileScreen(
        state = UserUiState(isLoading = false)
    )
}

@Preview
@Composable
private fun UserProfileErrorPreview() {
    UserProfileScreen(
        state = UserUiState(
            isLoading = false,
            error = stringResource(R.string.preview_error)
        )
    )
}