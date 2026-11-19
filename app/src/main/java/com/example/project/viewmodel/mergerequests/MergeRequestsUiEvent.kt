package com.example.project.viewmodel.mergerequests

sealed interface MergeRequestsUiEvent {
    data class Error(val message: String) : MergeRequestsUiEvent
}
