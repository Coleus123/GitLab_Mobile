package com.example.project.app.di.activity

import androidx.fragment.app.FragmentActivity
import com.example.project.app.ui.MainActivity
import com.example.project.core.presentation.BaseFragment
import com.example.project.feature.login.di.LoginComponent
import com.example.project.feature.main.di.MainComponent
import com.example.project.feature.mergerequest.di.MergeRequestComponent
import com.example.project.feature.mergerequests.di.MergeRequestsComponent
import com.example.project.feature.project.di.ProjectComponent
import com.example.project.feature.projects.di.ProjectsComponent
import com.example.project.feature.startup.di.StartupComponent
import com.example.project.feature.user.di.UserComponent
import dagger.BindsInstance
import dagger.Subcomponent

@ActivityScope
@Subcomponent(
    modules = [
        ActivitySubcomponentsModule::class,
        ActivityProvidesModule::class
    ]
)
interface ActivityComponent {

    fun inject(activity: MainActivity)
    fun inject(fragment: BaseFragment)
    fun loginComponent(): LoginComponent.Factory
    fun mainComponent(): MainComponent.Factory
    fun startupComponent(): StartupComponent.Factory
    fun projectsComponent(): ProjectsComponent.Factory
    fun projectComponent(): ProjectComponent.Factory
    fun mergeRequestsComponent(): MergeRequestsComponent.Factory
    fun mergeRequestComponent(): MergeRequestComponent.Factory
    fun userComponent(): UserComponent.Factory

    @Subcomponent.Factory
    interface Factory {
        fun create(
            @BindsInstance activity: FragmentActivity
        ): ActivityComponent
    }
}