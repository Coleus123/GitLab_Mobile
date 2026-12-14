package com.example.project.app.di

import android.content.Context
import com.example.project.core.network.ApiConfigRepository
import com.example.project.core.network.ApiProvider
import com.example.project.core.network.NetworkBindsModule
import com.example.project.core.network.NetworkProvidesModule
import com.example.project.feature.login.di.LoginComponent
import com.example.project.feature.main.di.MainComponent
import com.example.project.feature.mergerequest.di.MergeRequestComponent
import com.example.project.feature.mergerequests.di.MergeRequestsComponent
import com.example.project.feature.project.di.ProjectComponent
import com.example.project.feature.projects.di.ProjectsComponent
import com.example.project.feature.startup.di.StartupComponent
import com.example.project.feature.user.di.UserComponent
import dagger.BindsInstance
import dagger.Component
import jakarta.inject.Scope

@Scope
@Retention(AnnotationRetention.RUNTIME)
annotation class AppScope

@AppScope
@Component(modules = [
    AppModule::class,
    NetworkProvidesModule::class,
    NetworkBindsModule::class
])
interface AppComponent {
    fun startupComponent(): StartupComponent.Factory
    fun apiConfigRepository(): ApiConfigRepository
    fun apiProvider(): ApiProvider
    fun mergeRequestsComponent(): MergeRequestsComponent.Factory
    fun projectComponent(): ProjectComponent.Factory
    fun projectsComponent(): ProjectsComponent.Factory
    fun userComponent(): UserComponent.Factory
    fun mainComponent(): MainComponent.Factory
    fun loginComponent(): LoginComponent.Factory
    fun mergeRequestComponent(): MergeRequestComponent.Factory
    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }
}