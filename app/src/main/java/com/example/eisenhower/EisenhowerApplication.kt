package com.example.eisenhower

import android.app.Application
import com.example.eisenhower.data.AppContainer

class EisenhowerApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}