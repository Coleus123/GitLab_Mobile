package com.example.project.app.navigation

import androidx.fragment.app.FragmentActivity
import androidx.navigation.createGraph
import androidx.navigation.fragment.NavHostFragment
import com.example.project.R

class AppNavHost(
    private val activity: FragmentActivity
) {

    fun startFromAuth() {
        setupGraph(startDestination = AppRoutes.AuthGraph)
    }

    fun startFromMain() {
        setupGraph(startDestination = AppRoutes.MainGraph)
    }

    private fun setupGraph(startDestination: Any) {
        val navHostFragment = activity.supportFragmentManager
            .findFragmentById(R.id.nav_host_container) as NavHostFragment
        val navController = navHostFragment.navController
        val graphIsSet = runCatching { navController.graph }.isSuccess
        if (!graphIsSet) {
            navController.graph = navController.createGraph(startDestination = startDestination) {
                rootGraph()
            }
        }
    }
}