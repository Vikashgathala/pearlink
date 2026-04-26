package com.pearlink.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class PearLinkApp : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
