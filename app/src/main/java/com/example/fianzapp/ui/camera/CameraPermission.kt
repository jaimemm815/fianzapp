package com.example.fianzapp.ui.camera

/** UI state derived from the OS permission and whether a request has completed. */
internal enum class CameraPermission { GRANTED, ASK, DENIED_ONCE, DENIED_FOR_GOOD }

internal fun resolveCameraPermission(
    granted: Boolean,
    asked: Boolean,
    shouldShowRationale: Boolean
): CameraPermission = when {
    granted -> CameraPermission.GRANTED
    !asked -> CameraPermission.ASK
    shouldShowRationale -> CameraPermission.DENIED_ONCE
    else -> CameraPermission.DENIED_FOR_GOOD
}
