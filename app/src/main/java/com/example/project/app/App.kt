package com.example.project.app

import android.app.Application
import com.example.project.feature.mergerequests.di.DaggerMergeRequestsComponent
import com.example.project.feature.mergerequests.di.MergeRequestsComponent
import com.example.project.feature.project.di.DaggerProjectComponent
import com.example.project.feature.project.di.ProjectComponent
import com.example.project.feature.projects.di.DaggerProjectsComponent
import com.example.project.feature.projects.di.ProjectsComponent
import com.example.project.feature.user.di.DaggerUserComponent
import com.example.project.feature.user.di.UserComponent

class App : Application() {
    lateinit var mergeRequestsComponent: MergeRequestsComponent
    lateinit var projectComponent: ProjectComponent
    lateinit var projectsComponent: ProjectsComponent
    lateinit var userComponent: UserComponent

    override fun onCreate() {
        super.onCreate()
        mergeRequestsComponent = DaggerMergeRequestsComponent.create()
        projectComponent = DaggerProjectComponent.create()
        projectsComponent = DaggerProjectsComponent.create()
        userComponent = DaggerUserComponent.create()
    }
}