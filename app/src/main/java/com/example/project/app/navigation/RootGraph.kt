package com.example.project.app.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.fragment.fragment
import com.example.project.feature.startup.presentation.view.StartupFragment

fun NavGraphBuilder.rootGraph() {
    fragment<StartupFragment, AppRoutes.Startup> {}
    authGraph()
    mainGraph()
}