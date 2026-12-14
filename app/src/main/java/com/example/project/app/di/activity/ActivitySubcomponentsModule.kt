package com.example.project.app.di.activity

import com.example.project.feature.login.di.LoginComponent
import com.example.project.feature.main.di.MainComponent
import com.example.project.feature.mergerequest.di.MergeRequestComponent
import com.example.project.feature.mergerequests.di.MergeRequestsComponent
import com.example.project.feature.project.di.ProjectComponent
import com.example.project.feature.projects.di.ProjectsComponent
import com.example.project.feature.startup.di.StartupComponent
import com.example.project.feature.user.di.UserComponent
import dagger.Module

@Module(
    subcomponents = [
        LoginComponent::class,
        MainComponent::class,
        StartupComponent::class,
        ProjectsComponent::class,
        ProjectComponent::class,
        MergeRequestsComponent::class,
        MergeRequestComponent::class,
        UserComponent::class
    ]
)
interface ActivitySubcomponentsModule