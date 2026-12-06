package com.example.project.feature.user.di

import com.example.project.feature.user.presentation.view.UserFragment
import dagger.Component

@Component(modules = [UserModule::class])
interface UserComponent {
    fun inject(userFragment: UserFragment)
}