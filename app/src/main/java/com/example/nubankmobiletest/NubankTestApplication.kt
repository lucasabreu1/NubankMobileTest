package com.example.nubankmobiletest

import android.app.Application
import com.example.nubankmobiletest.di.AppContainer

class NubankTestApplication : Application() {

    val appContainer: AppContainer by lazy {
        AppContainer(this)
    }
}