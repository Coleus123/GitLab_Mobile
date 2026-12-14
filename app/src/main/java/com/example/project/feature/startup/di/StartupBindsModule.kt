package com.example.project.feature.startup.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.startup.presentation.viewmodel.StartupViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap
@Module
interface StartupBindsModule {
    @Binds
    @IntoMap
    @ViewModelKey(StartupViewModel::class)
    fun bindsStartupViewModel(startupViewModel: StartupViewModel): ViewModel
}