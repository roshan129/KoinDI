package com.roshanadke.koindi

import android.app.Application
import com.roshanadke.koindi.data.dataModule
import com.roshanadke.koindi.domain.domainModule
import com.roshanadke.koindi.ui.uiModule
import kotlinx.coroutines.Dispatchers
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.lazyModules

class BaseApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@BaseApplication)
            modules(
                dataModule,
                domainModule,
                uiModule
            )
        }
    }
}