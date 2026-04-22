package com.hazrat.androidapp

import android.app.Application
import com.hazrat.monolithaudiorecorder.di.initKoin
import org.koin.dsl.module


/**
 * @author hazratummar
 * Created on 19/03/26
 */

class BaseApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        initKoin {
            it.modules(
                module {
                    single { this@BaseApplication.applicationContext }
                }
            )
        }
    }

}