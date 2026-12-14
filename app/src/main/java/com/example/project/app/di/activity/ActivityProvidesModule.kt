package com.example.project.app.di.activity

import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
import androidx.fragment.app.FragmentManager
import com.example.project.R
import dagger.Module
import dagger.Provides

@Module
object ActivityProvidesModule {

    @Provides
    @ActivityScope
    fun provideFragmentManager(
        activity: FragmentActivity
    ): FragmentManager {
        return activity.supportFragmentManager
    }

    @Provides
    @ActivityScope
    fun provideFragmentContainer(
        activity: FragmentActivity
    ): FragmentContainerView {
        return FragmentContainerView(activity).apply {
            id = R.id.fragment_container
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }
    }
}