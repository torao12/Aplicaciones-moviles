package com.example.examensito

import android.app.Application
import com.example.examensito.di.AppContainer
import com.example.examensito.di.DefaultAppContainer

class HpApp : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}
