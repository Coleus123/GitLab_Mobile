package com.example.project.feature.project.di

import com.example.project.feature.project.presentation.view.ProjectFragment
import dagger.Component
import dagger.Subcomponent

@Subcomponent(modules = [ProjectModule::class])
interface ProjectComponent {

    fun inject(projectFragment: ProjectFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): ProjectComponent
    }
}