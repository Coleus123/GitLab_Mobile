package com.example.project.app.navigation

import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.project.feature.project.presentation.view.ProjectFragment
import com.example.project.feature.projects.presentation.view.ProjectsFragment

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Projects,
    ) {
        composable<AppRoutes.Projects> {
            ProjectsFragment(
                onNavigateToProject = { projectId ->
                    navController.navigate(AppRoutes.Project(projectId))
                }
            )
        }
        composable<AppRoutes.Project> { backStackEntry ->
            val args = backStackEntry.toRoute<AppRoutes.Project>()
            val projectId = args.projectId
            ProjectFragment(
                projectId = projectId,
                onNavigateToFiles = {},
                onNavigateToMergeRequests = {},
                onNavigateToIssues = {},
                onNavigateToPipelines = {},
            )
        }
    }
}