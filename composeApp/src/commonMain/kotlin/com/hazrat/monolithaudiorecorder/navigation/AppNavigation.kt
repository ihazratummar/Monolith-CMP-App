package com.hazrat.monolithaudiorecorder.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.hazrat.feature.recordscreen.ui.RecordScreen
import com.hazrat.feature.recordscreen.ui.RecordScreenViewModel
import com.hazrat.ui.permission.MokoPermissionManager
import com.hazrat.ui.permission.PermissionManager
import dev.icerock.moko.permissions.PermissionsController
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf


/**
 * @author hazratummar
 * Created on 19/03/26
 */

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    navHostController: NavHostController,
    permissionController: PermissionsController
) {
    NavHost(
        modifier = modifier,
        navController = navHostController,
        startDestination = Dest.HomeRoute
    ){
        composable<Dest.HomeRoute>{
            val viewModel = koinViewModel<RecordScreenViewModel>(
                parameters = {
                    parametersOf(
                        MokoPermissionManager(controller = permissionController) as PermissionManager
                    )
                }
            )
            val state by viewModel.state.collectAsState()
            RecordScreen(
                recordScreenState = state,
                recordScreenAction = viewModel::onAction
            )
        }
    }
}