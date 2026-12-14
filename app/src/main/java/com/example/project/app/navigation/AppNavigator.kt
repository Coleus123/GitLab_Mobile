package com.example.project.app.navigation

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.commit
import com.example.project.R
import com.example.project.app.di.activity.ActivityScope
import javax.inject.Inject

@ActivityScope
class AppNavigator @Inject constructor(
    private val fragmentManager: FragmentManager
) {

    fun navigate(fragment: Fragment) {
        fragmentManager.commit {
            setReorderingAllowed(true)
            replace(R.id.fragment_container, fragment)
            addToBackStack(null)
        }
    }

    fun navigateRoot(fragment: Fragment) {
        fragmentManager.popBackStackImmediate(
            null,
            FragmentManager.POP_BACK_STACK_INCLUSIVE
        )
        fragmentManager.commit {
            setReorderingAllowed(true)
            replace(R.id.fragment_container, fragment)
        }
    }
}