package com.example.project.feature.main.di

import com.example.project.feature.main.presentation.view.MainFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    MainModule::class,
])
interface MainComponent {
    fun inject(mainFragment: MainFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): MainComponent
    }
}