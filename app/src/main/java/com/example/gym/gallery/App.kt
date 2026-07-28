package com.example.gym.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("gym-face-roster", "engine ready=$ok ($message)") }
    }
}
