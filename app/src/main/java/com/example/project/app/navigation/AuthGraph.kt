package com.example.project.app.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.fragment.fragment
import androidx.navigation.navigation
import com.example.project.feature.login.presentation.view.LoginFragment

fun NavGraphBuilder.authGraph() {
    navigation<AppRoutes.AuthGraph>(startDestination = AppRoutes.Login) {
        fragment<LoginFragment, AppRoutes.Login> {}
    }
}