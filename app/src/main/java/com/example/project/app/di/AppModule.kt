package com.example.project.app.di

import com.example.project.feature.login.di.LoginComponent
import com.example.project.feature.main.di.MainComponent
import com.example.project.feature.mergerequest.di.MergeRequestComponent
import com.example.project.feature.mergerequests.di.MergeRequestsComponent
import com.example.project.feature.project.di.ProjectComponent
import com.example.project.feature.projects.di.ProjectsComponent
import com.example.project.feature.startup.di.StartupComponent
import com.example.project.feature.user.di.UserComponent
import dagger.Module

@Module(subcomponents = [
    MergeRequestsComponent::class,
    ProjectComponent::class,
    ProjectsComponent::class,
    UserComponent::class,
    MainComponent::class,
    LoginComponent::class,
    MergeRequestComponent::class,
    StartupComponent::class,
])
interface AppModule