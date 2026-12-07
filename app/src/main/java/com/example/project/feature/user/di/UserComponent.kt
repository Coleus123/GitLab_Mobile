package com.example.project.feature.user.di

import com.example.project.feature.user.presentation.view.UserFragment
import dagger.Component
import dagger.Subcomponent

@Subcomponent(modules = [UserModule::class])
interface UserComponent {

    fun inject(userFragment: UserFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): UserComponent
    }
}