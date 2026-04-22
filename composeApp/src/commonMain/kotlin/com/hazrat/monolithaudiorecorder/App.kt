package com.hazrat.monolithaudiorecorder

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.hazrat.monolithaudiorecorder.navigation.AppNavigation
import com.hazrat.ui.theme.MonolithTheme
import dev.icerock.moko.permissions.compose.BindEffect
import dev.icerock.moko.permissions.compose.rememberPermissionsControllerFactory
import org.jetbrains.compose.resources.painterResource

import monolithaudiorecorder.composeapp.generated.resources.Res
import monolithaudiorecorder.composeapp.generated.resources.compose_multiplatform

@Composable
fun App() {
    MonolithTheme {
        val navHostController = rememberNavController()
        val mokoFactory = rememberPermissionsControllerFactory()
        val controller = remember(mokoFactory){
            mokoFactory.createPermissionsController()
        }
        BindEffect(controller)
        AppNavigation(
            navHostController = navHostController,
            permissionController =  controller
        )

    }
}