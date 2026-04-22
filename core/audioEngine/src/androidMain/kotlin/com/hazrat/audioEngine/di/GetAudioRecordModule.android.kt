package com.hazrat.audioEngine.di

import android.content.Context
import com.hazrat.audioEngine.AudioRecorder
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun getAudioRecordModule(): Module = module {
    single { AudioRecorder(context = get<Context>() ) }
}