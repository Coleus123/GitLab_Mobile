package com.example.project.feature.main.di

import androidx.lifecycle.ViewModel
import com.example.project.core.di.viewmodel.ViewModelKey
import com.example.project.feature.main.presentation.viewmodel.MainViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface MainModule {
    @Binds
    @IntoMap
    @ViewModelKey(MainViewModel::class)
    fun bindsMainViewModel(mainViewModel: MainViewModel): ViewModel
}