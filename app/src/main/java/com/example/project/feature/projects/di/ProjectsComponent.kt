package com.example.project.feature.projects.di

import com.example.project.feature.projects.presentation.view.ProjectsFragment
import dagger.Component

@Component(modules = [ProjectsModule::class])
interface ProjectsComponent {
    fun inject(projectsFragment: ProjectsFragment)
}