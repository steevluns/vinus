package com.abdownloadmanager.android

import android.app.Application
import com.abdownloadmanager.android.di.Di

/** Android application entry point. Initializes the app-wide Koin graph. */
class ABDMApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Di.boot(this)
    }
}
