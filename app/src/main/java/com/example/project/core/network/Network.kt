package com.example.project.core.network

import kotlinx.coroutines.delay
import java.io.IOException
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

suspend fun simulateNetwork() {
    delay(1.seconds)
    if (Random.nextInt(10) < 3) throw IOException()
}