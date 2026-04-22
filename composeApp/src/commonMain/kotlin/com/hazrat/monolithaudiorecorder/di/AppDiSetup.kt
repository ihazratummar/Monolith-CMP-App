package com.hazrat.monolithaudiorecorder.di

import com.hazrat.audioEngine.di.getAudioRecordModule
import com.hazrat.feature.recordscreen.ui.di.getRecordScreenUiModel
import com.hazrat.ui.di.getCommonUiModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin


/**
 * @author hazratummar
 * Created on 19/03/26
 */

fun initKoin(koinApplication: ((KoinApplication) -> Unit)? = null){
    startKoin {
        koinApplication?.invoke(this)
        modules(
            getCommonUiModule(),
            getRecordScreenUiModel(),
            getAudioRecordModule()
        )
    }
}