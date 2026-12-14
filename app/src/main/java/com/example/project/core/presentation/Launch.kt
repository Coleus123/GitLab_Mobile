package com.example.project.core.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

fun CoroutineScope.launchSafe(
    context: CoroutineContext = EmptyCoroutineContext,
    onError: suspend (Throwable) -> Unit = {},
    blockFinally: () -> Unit = {},
    block: suspend CoroutineScope.() -> Unit
): Job {
    return launch(context) {
        try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            onError(e)
        } finally {
            blockFinally()
        }
    }
}

fun ViewModel.launch(
    context: CoroutineContext = EmptyCoroutineContext,
    onError: suspend (Throwable) -> Unit = {},
    blockFinally: () -> Unit = {},
    block: suspend CoroutineScope.() -> Unit
): Job {
    return viewModelScope.launchSafe(
        context = context + DefaultExceptionHandlerHolder.defaultHandler,
        onError = onError,
        block = block,
        blockFinally = blockFinally
    )
}

object DefaultExceptionHandlerHolder {
    val defaultHandler = CoroutineExceptionHandler { _, throwable ->
        Log.e("ViewModel", "Произошло исключение", throwable)
    }
}