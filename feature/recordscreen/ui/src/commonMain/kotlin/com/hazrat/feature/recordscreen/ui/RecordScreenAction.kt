package com.hazrat.feature.recordscreen.ui


/**
 * @author hazratummar
 * Created on 16/04/26
 */

sealed interface RecordScreenAction {

    data object StartRecord : RecordScreenAction
    data object StopRecord : RecordScreenAction
}