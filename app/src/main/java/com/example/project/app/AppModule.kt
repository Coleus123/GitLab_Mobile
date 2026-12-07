package com.example.project.app

import com.example.project.feature.mergerequests.di.MergeRequestsComponent
import com.example.project.feature.project.di.ProjectComponent
import com.example.project.feature.projects.di.ProjectsComponent
import com.example.project.feature.user.di.UserComponent
import dagger.Module

@Module(subcomponents = [
    MergeRequestsComponent::class,
    ProjectComponent::class,
    ProjectsComponent::class,
    UserComponent::class
])
interface AppModule