package com.example.project.feature.projects.di

import com.example.project.feature.projects.presentation.view.ProjectsFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    ProjectsBindsModule::class,
    ProjectsProvidesModule::class,
])
interface ProjectsComponent {
    fun inject(projectsFragment: ProjectsFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): ProjectsComponent
    }
}