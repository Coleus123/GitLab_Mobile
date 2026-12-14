package com.example.project.feature.login.di

import com.example.project.feature.login.presentation.view.LoginFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    LoginBindsModule::class,
])
interface LoginComponent {
    fun inject(loginFragment: LoginFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): LoginComponent
    }
}