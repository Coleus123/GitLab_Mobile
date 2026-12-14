package com.example.project.feature.user.di

import com.example.project.feature.user.presentation.view.UserFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    UserBindsModule::class,
    UserProvidesModule::class,
])
interface UserComponent {

    fun inject(userFragment: UserFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): UserComponent
    }
}