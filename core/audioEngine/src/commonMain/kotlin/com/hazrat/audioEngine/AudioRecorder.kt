package com.hazrat.audioEngine


/**
 * @author hazratummar
 * Created on 25/03/26
 */

expect class AudioRecorder {

    fun start(filePath: String)
    fun stop() : String
    fun pause()
    fun resume()
    fun getAmplitude(): Int

}