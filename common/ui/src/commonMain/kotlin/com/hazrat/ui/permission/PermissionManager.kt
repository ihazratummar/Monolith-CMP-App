package com.hazrat.ui.permission

import dev.icerock.moko.permissions.Permission


/**
 * @author hazratummar
 * Created on 19/03/26
 */

interface PermissionManager {


    suspend fun isGranted(permission: Permission) : Boolean

    suspend fun request(permission: Permission) : Boolean

    fun openSetting()

}