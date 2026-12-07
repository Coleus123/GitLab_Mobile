package com.example.project.feature.mergerequests.di

import com.example.project.feature.mergerequests.presentation.view.MergeRequestsFragment
import dagger.Component
import dagger.Subcomponent

@Subcomponent(modules = [MergeRequestsModule::class])
interface MergeRequestsComponent {

    fun inject(mergeRequestsFragment: MergeRequestsFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): MergeRequestsComponent
    }
}