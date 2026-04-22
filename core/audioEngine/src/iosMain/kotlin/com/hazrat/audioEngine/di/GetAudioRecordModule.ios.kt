package com.hazrat.audioEngine.di

import com.hazrat.audioEngine.AudioRecorder
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun getAudioRecordModule(): Module = module {
    single { AudioRecorder() }
}