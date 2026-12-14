package com.example.project.app.di

import android.content.Context
import com.example.project.app.di.activity.ActivityComponent
import com.example.project.core.network.NetworkBindsModule
import com.example.project.core.network.NetworkProvidesModule
import dagger.BindsInstance
import dagger.Component

@AppScope
@Component(
    modules = [
        AppModule::class,
        NetworkProvidesModule::class,
        NetworkBindsModule::class
    ]
)
interface AppComponent {

    fun activityComponent(): ActivityComponent.Factory

    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance context: Context
        ): AppComponent
    }
}