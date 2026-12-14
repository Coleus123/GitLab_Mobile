
package com.example.project.app.navigation

import android.os.Bundle
import androidx.fragment.app.Fragment
import com.example.project.feature.login.presentation.view.LoginFragment
import com.example.project.feature.main.presentation.view.MainFragment
import com.example.project.feature.mergerequest.presentation.view.MergeRequestFragment
import com.example.project.feature.mergerequests.presentation.view.MergeRequestsFragment
import com.example.project.feature.project.presentation.view.ProjectFragment
import com.example.project.feature.projects.presentation.view.ProjectsFragment
import com.example.project.feature.startup.presentation.view.StartupFragment
import com.example.project.feature.user.presentation.view.UserFragment

object AppRoutes {

    object Startup {
        fun startup(): Fragment = StartupFragment()
    }

    object Auth{
        fun login(): Fragment = LoginFragment()
    }

    object Main{
        fun main(): Fragment = MainFragment()
        fun user(): Fragment = UserFragment()
        fun mergeRequests(projectId: Long? = null): Fragment =
            MergeRequestsFragment().apply {
                arguments = Bundle().apply {
                    projectId?.let { putLong(PROJECT_ID, it) }
                }
            }
        fun projects(): Fragment = ProjectsFragment()
        fun project(projectId: Long): Fragment =
            ProjectFragment().apply {
                arguments = Bundle().apply {
                    putLong(PROJECT_ID, projectId)
                }
            }
        fun mergeRequest(projectId: Long, mergeRequestIid: Long): Fragment =
            MergeRequestFragment().apply {
                arguments = Bundle().apply {
                    putLong(PROJECT_ID, projectId)
                    putLong(MERGE_REQUEST_IID, mergeRequestIid)
                }
            }
    }

    const val PROJECT_ID = "project_id"
    const val MERGE_REQUEST_IID = "merge_request_iid"
}
