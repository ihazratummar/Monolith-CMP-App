package com.hazrat.monolithaudiorecorder

import androidx.compose.ui.window.ComposeUIViewController
import com.hazrat.monolithaudiorecorder.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }