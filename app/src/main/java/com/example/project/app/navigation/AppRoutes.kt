package com.example.project.app.navigation

import kotlinx.serialization.Serializable

object AppRoutes {
    @Serializable
    object Projects

    @Serializable
    data class Project(val projectId: Long)
}