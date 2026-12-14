
package com.example.project.app.navigation

import kotlinx.serialization.Serializable

object AppRoutes {

    @Serializable
    data object AuthGraph

    @Serializable
    data object Login

    @Serializable
    data object MainGraph

    @Serializable
    data object Main

    @Serializable
    data object Projects

    @Serializable
    data class Project(
        val projectId: Long
    )

    @Serializable
    data object User
    @Serializable
    data class MergeRequests(val projectId: Long? = null)
    @Serializable
    data class MergeRequest(
        val projectId: Long,
        val mergeRequestIid: Long,
    )
    @Serializable
    data object Startup
}
