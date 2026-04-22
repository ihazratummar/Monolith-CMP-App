package com.hazrat.feature.recordscreen.ui

import androidx.compose.runtime.Immutable

@Immutable
data class RecordScreenState(
    val isRecording: Boolean = false,
    val isPaused: Boolean = false,
    val amplitude: Int = 0
)
