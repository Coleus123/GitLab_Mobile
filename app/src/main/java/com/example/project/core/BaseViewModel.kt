package com.example.project.core

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

abstract class BaseViewModel<T : UiState, A : UiAction>(
    initialState: T
) : ViewModel() {

    private val mutableState = MutableStateFlow(initialState)
    val state: StateFlow<T> = mutableState.asStateFlow()

    abstract fun onAction(action: A)

    protected fun updateState(reducer: T.() -> T) {
        mutableState.update { it.reducer() }
    }
}