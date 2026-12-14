
package com.example.project.app.ui

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
import com.example.project.app.di.activity.ActivityComponent
import com.example.project.app.navigation.AppNavigator
import com.example.project.app.navigation.AppRoutes
import javax.inject.Inject

class MainActivity : FragmentActivity() {

    var activityComponent: ActivityComponent? = null
    @Inject
    lateinit var appNavigator: AppNavigator
    @Inject lateinit var fragmentContainer: FragmentContainerView

    override fun onCreate(savedInstanceState: Bundle?) {
        activityComponent = requireNotNull((application as App).appComponent)
            .activityComponent()
            .create(this)
        activityComponent?.inject(this)
        super.onCreate(savedInstanceState)
        setContentView(fragmentContainer)
        if (savedInstanceState == null) {
            appNavigator.navigateRoot(AppRoutes.Startup.startup())
        }
    }
}