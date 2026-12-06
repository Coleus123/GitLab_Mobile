package com.example.project.feature.project.di

import com.example.project.feature.project.presentation.view.ProjectFragment
import dagger.Component

@Component(modules = [ProjectModule::class])
interface ProjectComponent {
    fun inject(projectFragment: ProjectFragment)
}