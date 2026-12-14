package com.example.project.app.navigation

import android.os.Bundle
import androidx.navigation.createGraph
import androidx.navigation.fragment.NavHostFragment

class AppNavHostFragment : NavHostFragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        navController.graph = navController.createGraph(
            startDestination = AppRoutes.Startup
        ) {
            rootGraph()
        }
    }
}