package com.example.project.feature.project.di

import com.example.project.feature.project.presentation.view.ProjectFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    ProjectBindsModule::class,
    ProjectProvidesModule::class,
])
interface ProjectComponent {

    fun inject(projectFragment: ProjectFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): ProjectComponent
    }
}