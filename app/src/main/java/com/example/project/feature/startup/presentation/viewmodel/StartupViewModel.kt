package com.example.project.feature.startup.presentation.viewmodel

import com.example.project.core.network.ApiConfigRepository
import com.example.project.core.network.ApiProvider
import com.example.project.core.presentation.BaseViewModel
import com.example.project.core.presentation.launch
import com.example.project.feature.startup.presentation.model.StartupReducer.effectHandled
import com.example.project.feature.startup.presentation.model.StartupReducer.navigateToAuth
import com.example.project.feature.startup.presentation.model.StartupReducer.navigateToMain
import com.example.project.feature.startup.presentation.model.StartupUiAction
import com.example.project.feature.startup.presentation.model.StartupUiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class StartupViewModel @Inject constructor(
    private val apiConfigRepository: ApiConfigRepository,
    private val apiProvider: ApiProvider
) : BaseViewModel<StartupUiState, StartupUiAction>(StartupUiState()) {

    override fun onAction(action: StartupUiAction) {
        when (action) {
            is StartupUiAction.CheckConfig -> checkConfig()
            StartupUiAction.EffectHandled -> effectHandled()
        }
    }

    private fun effectHandled() {
        updateState { effectHandled() }
    }

    private fun checkConfig() {
        launch {
            val config = withContext(Dispatchers.IO) {
                apiConfigRepository.getConfig()
            }
            if (config != null) {
                apiProvider.initialize(config)
                navigateToMain()
            } else {
                navigateToAuth()
            }
        }
    }

    private fun navigateToMain(){
        updateState { navigateToMain() }
    }

    private fun navigateToAuth(){
        updateState { navigateToAuth() }
    }
}