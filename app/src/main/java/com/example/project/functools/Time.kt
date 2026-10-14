package com.example.project.functools

import com.example.project.remoteDataSource.FakeRemoteDataSource
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import java.io.IOException
import kotlin.system.measureTimeMillis

suspend fun measureSequentialFunctions(remoteDataSource: FakeRemoteDataSource): Long {
    return measureTimeMillis {
        try {
            remoteDataSource.getProjects()
        } catch (e: IOException) {
            println("Ошибка $e")
        }
        try {
            remoteDataSource.getUser(1)
        } catch (e: IOException) {
            println("Ошибка $e")
        }
    }
}

suspend fun measureAsyncFunctions(remoteDataSource: FakeRemoteDataSource): Long {
    return coroutineScope {
        measureTimeMillis {
            val first = async {
                try {
                    remoteDataSource.getProjects()
                } catch (e: IOException) {
                    println("Ошибка $e")
                }
            }
            val second = async {
                try {
                    remoteDataSource.getUser(1)
                } catch (e: IOException) {
                    println("Ошибка $e")
                }
            }
            awaitAll(first, second)
        }
    }
}