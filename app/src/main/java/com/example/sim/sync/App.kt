package com.example.sim.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("sim-shop-offline", "engine ready=$ok ($message)") }
    }
}
