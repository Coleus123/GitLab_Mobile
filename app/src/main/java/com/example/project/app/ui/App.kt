package com.example.project.app.ui

import android.app.Application
import com.example.project.app.di.AppComponent
import com.example.project.app.di.DaggerAppComponent

class App : Application() {

    var appComponent: AppComponent? = null

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.factory().create(this)
    }
}