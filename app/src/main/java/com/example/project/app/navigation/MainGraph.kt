
package com.example.project.app.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.fragment.fragment
import androidx.navigation.navigation
import com.example.project.feature.main.presentation.view.MainFragment
import com.example.project.feature.mergerequest.presentation.view.MergeRequestFragment
import com.example.project.feature.mergerequests.presentation.view.MergeRequestsFragment
import com.example.project.feature.project.presentation.view.ProjectFragment
import com.example.project.feature.projects.presentation.view.ProjectsFragment
import com.example.project.feature.user.presentation.view.UserFragment

fun NavGraphBuilder.mainGraph() {

    navigation<AppRoutes.MainGraph>(
        startDestination = AppRoutes.Main
    ) {
        fragment<MainFragment, AppRoutes.Main> {}
        fragment<ProjectsFragment, AppRoutes.Projects> {}
        fragment<ProjectFragment, AppRoutes.Project> {}
        fragment<UserFragment, AppRoutes.User> {}
        fragment<MergeRequestsFragment, AppRoutes.MergeRequests>{}
        fragment<MergeRequestFragment, AppRoutes.MergeRequest>{}
    }
}
