package com.hazrat.monolithaudiorecorder.navigation

import kotlinx.serialization.Serializable


/**
 * @author hazratummar
 * Created on 19/03/26
 */

sealed interface Dest {

    @Serializable
    data object HomeRoute: Dest
    @Serializable
    data object AudioRecorderLibraryRoute: Dest

    @Serializable
    data class RecordingDetailsRoute(val id: String) : Dest

    @Serializable
    data object SettingsRoute: Dest

}