package com.example.tapam_002

import android.app.Application
import com.example.tapam_002.repositori.ContainerApp

class StockNGoApplication : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerApp()
    }
}