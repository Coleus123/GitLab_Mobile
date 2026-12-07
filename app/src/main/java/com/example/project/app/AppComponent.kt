package com.example.project.app

import android.content.Context
import com.example.project.feature.mergerequests.di.MergeRequestsComponent
import com.example.project.feature.project.di.ProjectComponent
import com.example.project.feature.projects.di.ProjectsComponent
import com.example.project.feature.user.di.UserComponent
import dagger.BindsInstance
import dagger.Component
import jakarta.inject.Scope

@Scope
@Retention(AnnotationRetention.RUNTIME)
annotation class AppScope

@AppScope
@Component(modules = [AppModule::class])
interface AppComponent {

    fun mergeRequestsComponent(): MergeRequestsComponent.Factory
    fun projectComponent(): ProjectComponent.Factory
    fun projectsComponent(): ProjectsComponent.Factory
    fun userComponent(): UserComponent.Factory

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }
}