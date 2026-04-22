package com.hazrat.audioEngine

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import java.io.File

actual class AudioRecorder(private val context: Context) {


    private var recorder : MediaRecorder? = null
    private var currentFilePath: String = ""
    private var isPaused : Boolean = false

    actual fun start(filePath: String) {
        currentFilePath = filePath
        File(filePath).parentFile?.mkdirs()

        recorder =  createRecorder().apply {
            // 🔑 Fix #2: VOICE_COMMUNICATION enables Android's built-in
            //    noise suppression, echo cancellation & AGC (auto gain control)

            setAudioSource(MediaRecorder.AudioSource.VOICE_COMMUNICATION)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setAudioChannels(1)
            setAudioEncodingBitRate(128_000)
            setAudioSamplingRate(44_100)
            setOutputFile(filePath)

            try {
                prepare()
                start()
            }catch (e: Exception) {
                release()
                recorder = null
                throw e
            }

        }

        isPaused = false
    }

    actual fun stop(): String {
        recorder?.apply {
            try {
                if (!isPaused) stop()
            }catch (e: Exception){
                // Recoder was already in error state
            }finally {
                release()
            }
        }
        recorder = null
        isPaused = false
        return currentFilePath
    }

    actual fun pause() {

        if (!isPaused){
            recorder?.pause()
            isPaused = true
        }

    }

    actual fun resume() {
        if (isPaused){
            recorder?.resume()
            isPaused = false
        }

    }

    actual fun getAmplitude(): Int {
        return recorder?.maxAmplitude ?: 0
    }

    private fun  createRecorder(): MediaRecorder {
        return  if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(context)
        }else{
            @Suppress("DEPRECATION")
            MediaRecorder()
        }
    }
}