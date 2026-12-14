package com.example.project.app.di

import com.example.project.app.di.activity.ActivityComponent
import dagger.Module

@Module(
    subcomponents = [
        ActivityComponent::class
    ]
)
interface AppModule