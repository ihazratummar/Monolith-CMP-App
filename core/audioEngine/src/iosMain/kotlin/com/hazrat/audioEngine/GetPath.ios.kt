package com.hazrat.audioEngine

import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSCachesDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSSearchPathForDirectoriesInDomains
import platform.Foundation.NSUserDomainMask
import platform.Foundation.timeIntervalSince1970


// ── Path helper ───────────────────────────────────────────────────────────────
// Uses NSCachesDirectory  →  <app-sandbox>/Library/Caches/audio_recordings/
// • No permission required — fully inside the app sandbox
// • iOS may purge cache when storage is low (same as Android cacheDir)
// • For recordings that must survive purges, swap NSCachesDirectory
//   for NSDocumentDirectory (still no permission needed, never auto-purged)
@OptIn(ExperimentalForeignApi::class)
actual fun getRecordingPath(): String {

    val fileManager = NSFileManager.defaultManager

    // Resolve the Caches directory path
    val cachePaths = NSSearchPathForDirectoriesInDomains(
        directory = NSCachesDirectory,
        domainMask = NSUserDomainMask,
        expandTilde = true
    )

    val cacheDir = cachePaths.first() as String

    // Create subfolder
    val recordingsDir = "$cacheDir/audio_recordings"
    fileManager.createDirectoryAtPath(
        path = recordingsDir,
        withIntermediateDirectories = true,
        attributes = null,
        error = null
    )

    val timestamp = (platform.Foundation.NSDate().timeIntervalSince1970 * 1000).toLong()
    return "$recordingsDir/rec_$timestamp.m4a"



}