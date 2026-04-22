package com.hazrat.feature.recordscreen.ui.di

import com.hazrat.feature.recordscreen.ui.RecordScreenViewModel
import com.hazrat.ui.permission.PermissionManager
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


/**
 * @author hazratummar
 * Created on 16/04/26
 */

fun getRecordScreenUiModel(): Module = module {

    viewModel<RecordScreenViewModel>{ params ->
        RecordScreenViewModel(
            permissionManager = params.get<PermissionManager>(),
            audioRecorder = get()
        )
    }

}