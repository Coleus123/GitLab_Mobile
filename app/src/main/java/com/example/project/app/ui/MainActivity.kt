package com.example.project.app.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import com.example.project.R
import com.example.project.app.navigation.AppNavHost
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val appComponent = requireNotNull((application as App).appComponent)
        val repository = appComponent.apiConfigRepository()
        val apiProvider = appComponent.apiProvider()
        val navHost = AppNavHost(this)
        lifecycleScope.launch {
            val config = withContext(Dispatchers.IO) { repository.getConfig() }
            if (config != null) {
                apiProvider.initialize(config)
                navHost.startFromMain()
            } else {
                navHost.startFromAuth()
            }
        }
    }
}