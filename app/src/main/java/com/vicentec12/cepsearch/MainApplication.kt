package com.vicentec12.cepsearch

import android.app.Application
import com.vicentec12.cepsearch.di.dataModule
import com.vicentec12.cepsearch.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(level = Level.DEBUG)
            androidContext(this@MainApplication)
            modules(
                dataModule,
                viewModelModule,
            )
        }
    }
}