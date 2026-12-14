package com.example.project.feature.startup.di

import com.example.project.feature.startup.presentation.view.StartupFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    StartupBindsModule::class,
])
interface StartupComponent {

    fun inject(startupFragment: StartupFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): StartupComponent
    }
}