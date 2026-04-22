package com.hazrat.audioEngine

import android.content.Context


object AudioEngineContext {
    lateinit var appContext : Context

    fun init(context: Context) {
        appContext = context.applicationContext
    }
}


actual fun getRecordingPath(): String {
    val dir = AudioEngineContext.appContext.cacheDir
        .resolve("audio_recordings")
        .also { it.mkdirs() }

    val filename = "rec_${System.currentTimeMillis()}.m4a"
    return dir.resolve(filename).absolutePath
}