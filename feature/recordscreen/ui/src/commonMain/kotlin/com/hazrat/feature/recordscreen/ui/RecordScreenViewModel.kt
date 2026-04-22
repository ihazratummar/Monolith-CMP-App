package com.hazrat.feature.recordscreen.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hazrat.audioEngine.AudioRecorder
import com.hazrat.audioEngine.getRecordingPath
import com.hazrat.ui.permission.PermissionManager
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.microphone.RECORD_AUDIO
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.logger.Level
import org.koin.core.logger.Logger


/**
 * @author hazratummar
 * Created on 16/04/26
 */

class RecordScreenViewModel(
    private val permissionManager: PermissionManager,
    private val audioRecorder: AudioRecorder
) : ViewModel() {


    private val _recordScreenState = MutableStateFlow(RecordScreenState())
    val state = _recordScreenState.asStateFlow()
    
    private var amplitudeJob: Job? = null
    fun onAction(action: RecordScreenAction) {
        when (action) {
            RecordScreenAction.StartRecord -> {
                startRecording()
            }

            RecordScreenAction.StopRecord -> {
                stopRecording()
            }
        }
    }

    fun startRecording() {
        viewModelScope.launch {
            if (permissionManager.isGranted(Permission.RECORD_AUDIO)) {
                audioRecorder.start(getRecordingPath())
                _recordScreenState.update {
                    it.copy(
                        isRecording = true,
                        isPaused = false
                    )
                }
                startAmplitudePolling()
            } else {
                permissionManager.request(permission = Permission.RECORD_AUDIO)
            }
        }
    }

    private fun startAmplitudePolling() {
        amplitudeJob?.cancel()
        amplitudeJob = viewModelScope.launch {
            while (_recordScreenState.value.isRecording && !_recordScreenState.value.isPaused) {
                _recordScreenState.update { it.copy(amplitude = audioRecorder.getAmplitude()) }
                delay(50) // Poll every 50ms
            }
        }
    }

    fun stopRecording() {
        viewModelScope.launch {
            amplitudeJob?.cancel()
            _recordScreenState.update { it.copy(amplitude = 0) }
            if (_recordScreenState.value.isRecording) {
                val file = audioRecorder.stop()
                _recordScreenState.update {
                    it.copy(
                        isRecording = false
                    )
                }

                println(file)
            }
        }
    }

    fun pauseRecording() {
        viewModelScope.launch {
            if (_recordScreenState.value.isRecording) {
                amplitudeJob?.cancel()
                audioRecorder.pause()
                _recordScreenState.update {
                    it.copy(
                        isPaused = true,
                        amplitude = 0
                    )
                }
            }
        }
    }

    fun resumeRecording() {
        viewModelScope.launch {
            if (_recordScreenState.value.isRecording && _recordScreenState.value.isPaused) {
                audioRecorder.resume()
                _recordScreenState.update {
                    it.copy(
                        isPaused = false,
                        isRecording = true
                    )
                }
                startAmplitudePolling()
            }
        }
    }
}