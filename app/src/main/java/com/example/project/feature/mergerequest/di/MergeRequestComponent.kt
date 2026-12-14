package com.example.project.feature.mergerequest.di

import com.example.project.feature.mergerequest.presentation.view.MergeRequestFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    MergeRequestBindsModule::class,
    MergeRequestProvidesModule::class,
])
interface MergeRequestComponent {
    fun inject(mergeRequestFragment: MergeRequestFragment)

    @Subcomponent.Factory
    interface Factory{
        fun create(): MergeRequestComponent
    }
}