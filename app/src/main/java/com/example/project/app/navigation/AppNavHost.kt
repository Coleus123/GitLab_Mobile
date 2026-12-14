
package com.example.project.app.navigation

import androidx.fragment.app.FragmentActivity
import androidx.navigation.createGraph
import androidx.navigation.fragment.NavHostFragment
import com.example.project.R

class AppNavHost(
    private val activity: FragmentActivity
) {

    fun setup() {
        val navHostFragment = activity.supportFragmentManager
            .findFragmentById(R.id.nav_host_container) as NavHostFragment
        val navController = navHostFragment.navController
        navController.graph = navController.createGraph(
            startDestination = AppRoutes.Startup
        ) {
            rootGraph()
        }
    }
}