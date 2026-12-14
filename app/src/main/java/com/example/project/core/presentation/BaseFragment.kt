package com.example.project.core.presentation

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import com.example.project.app.navigation.AppNavigator
import com.example.project.app.ui.MainActivity
import javax.inject.Inject

abstract class BaseFragment : Fragment() {

    @Inject
    lateinit var appNavigator: AppNavigator

    override fun onAttach(context: Context) {
        super.onAttach(context)
        requireNotNull((requireActivity() as MainActivity)
            .activityComponent)
            .inject(this)
    }
    private val rootView: ComposeView
        get() = view as ComposeView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View = ComposeView(requireContext())

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setViewContent()
    }

    @Composable
    abstract fun Content()

    private fun setViewContent() {
        rootView.setContent {
            Content()
        }
    }
}