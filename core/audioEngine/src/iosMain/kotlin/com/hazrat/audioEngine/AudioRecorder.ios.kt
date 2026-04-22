package com.hazrat.audioEngine

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.get
import platform.AVFAudio.AVAudioEngine
import platform.AVFAudio.AVAudioFile
import platform.AVFAudio.AVAudioFormat
import platform.AVFAudio.AVAudioMixerNode
import platform.AVFAudio.AVAudioPCMFormatFloat32
import platform.AVFAudio.AVAudioSession
import platform.AVFAudio.AVAudioSessionCategoryPlayAndRecord
import platform.AVFAudio.AVAudioSessionModeVoiceChat
import platform.AVFAudio.AVEncoderAudioQualityKey
import platform.AVFAudio.AVEncoderBitRateKey
import platform.AVFAudio.AVFormatIDKey
import platform.AVFAudio.AVNumberOfChannelsKey
import platform.AVFAudio.AVSampleRateKey
import platform.AVFAudio.setActive
import platform.CoreAudioTypes.kAudioFormatMPEG4AAC
import platform.Foundation.NSURL
import kotlin.concurrent.Volatile
import kotlin.math.pow
import platform.Foundation.NSError
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.value
import kotlinx.cinterop.ObjCObjectVar
import platform.AVFAudio.AVAudioRecorder
import kotlin.math.pow

@OptIn(ExperimentalForeignApi::class)
actual class AudioRecorder {

    private var audioRecorder: AVAudioRecorder? = null
    private var currentFilepath: String = ""

    @Volatile private var isPaused = false

    actual fun start(filePath: String) {
        currentFilepath = filePath

        val session = AVAudioSession.sharedInstance()

        // Configure session for Hardware-Level Voice Processing (Echo Cancel + Noise Reduction)
        // ⚠️ NOTE: This mode often causes complete silence on iOS Simulators. Test on a physical device!
        session.setCategory(
            category = AVAudioSessionCategoryPlayAndRecord,
            mode = platform.AVFAudio.AVAudioSessionModeVoiceChat,
            options = 0x08uL or 0x04uL, // DefaultToSpeaker + AllowBluetooth
            error = null
        )
        session.setActive(true, error = null)

        val settings = mapOf<Any?, Any?>(
            AVFormatIDKey to kAudioFormatMPEG4AAC.toInt(),
            AVSampleRateKey to 44100.0,
            AVNumberOfChannelsKey to 1,
            AVEncoderAudioQualityKey to 127 // AVAudioQualityMax = 0x7F
        )

        val url = platform.Foundation.NSURL.fileURLWithPath(filePath)
        
        memScoped {
            val errorPtr = alloc<ObjCObjectVar<NSError?>>()
            val recorder = AVAudioRecorder(url, settings, errorPtr.ptr)
            if (recorder == null) {
                println("AVAudioRecorder creation failed: ${errorPtr.value?.localizedDescription}")
                return@memScoped
            }
            audioRecorder = recorder
        }

        audioRecorder?.meteringEnabled = true
        audioRecorder?.prepareToRecord()
        audioRecorder?.record()
        isPaused = false
    }

    actual fun stop(): String {
        audioRecorder?.stop()
        audioRecorder = null
        isPaused = false

        AVAudioSession.sharedInstance().setActive(false, error = null)
        return currentFilepath
    }

    actual fun pause() {
        if (!isPaused) {
            isPaused = true
            audioRecorder?.pause()
        }
    }

    actual fun resume() {
        if (isPaused) {
            isPaused = false
            audioRecorder?.record()
        }
    }

    actual fun getAmplitude(): Int {
        val recorder = audioRecorder ?: return 0
        recorder.updateMeters()
        // iOS provides amplitude in decibels (usually -160 to 0)
        // Convert dB to linear scale 0.0 - 1.0, then scale to 32767
        val powerDb = recorder.averagePowerForChannel(0u)
        return if (powerDb <= -160f) {
            0
        } else {
            val linear = 10.0.pow((powerDb / 20.0).toDouble())
            (linear * 32767).toInt().coerceIn(0, 32767)
        }
    }
}