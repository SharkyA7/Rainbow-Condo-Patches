package com.rainbowcondogames.app.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.SupportedAbi

object Constants {
    val COMPATIBILITY_RAINBOW_CONDO = Compatibility(
        name = "Rainbow Condo",
        packageName = "com.rainbowcondogames.app",
        apkFileType = ApkFileType.APK,
        appIconColor = 0xFF6B35, // Orange-ish color from app icon
        targets = listOf(
            // Version 0.1.0 (versionCode 16) - confirmed working
            AppTarget(
                version = "0.1.0",
                versionCodes = mapOf(
                    SupportedAbi.ARM64_V8A to 16,
                    SupportedAbi.ARMEABI_V7A to 16
                )
            ),
            // Experimental support for future versions
            AppTarget(
                version = null,
                isExperimental = true
            )
        )
    )
}