package com.example.project.app.navigation

import androidx.navigation.NavGraphBuilder

fun NavGraphBuilder.rootGraph() {
    authGraph()
    mainGraph()
}