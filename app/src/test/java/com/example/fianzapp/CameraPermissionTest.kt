package com.example.fianzapp

import com.example.fianzapp.ui.camera.CameraPermission
import com.example.fianzapp.ui.camera.resolveCameraPermission
import org.junit.Assert.assertEquals
import org.junit.Test

class CameraPermissionTest {
    @Test
    fun firstVisitRequestsPermission() {
        assertEquals(CameraPermission.ASK, resolveCameraPermission(false, false, false))
    }

    @Test
    fun deniedAndRecreatedShowsRationaleInsteadOfLoading() {
        assertEquals(CameraPermission.DENIED_ONCE, resolveCameraPermission(false, true, true))
    }

    @Test
    fun permanentlyDeniedAndRecreatedOffersSettings() {
        assertEquals(CameraPermission.DENIED_FOR_GOOD, resolveCameraPermission(false, true, false))
    }

    @Test
    fun systemGrantOverridesPreviousDenial() {
        assertEquals(CameraPermission.GRANTED, resolveCameraPermission(true, true, false))
    }

    @Test
    fun alreadyGrantedDoesNotAskAgain() {
        assertEquals(CameraPermission.GRANTED, resolveCameraPermission(true, false, false))
    }

    @Test
    fun revokedPermissionDoesNotRemainGranted() {
        assertEquals(CameraPermission.DENIED_FOR_GOOD, resolveCameraPermission(false, true, false))
    }
}
