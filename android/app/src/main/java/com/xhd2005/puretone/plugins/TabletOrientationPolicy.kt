package com.xhd2005.puretone.plugins

import android.content.pm.ActivityInfo

/**
 * Landscape-first screen orientation policy for every Android form factor.
 * - Phones, tablets and unfolded foldables are held in landscape through
 *   SCREEN_ORIENTATION_SENSOR_LANDSCAPE, so the wide desktop-style shell (grouped sidebar,
 *   card grid, player dock) is always what the user sees.
 * - TV keeps sensor-landscape, car head units keep FULL_USER (they are dash-mounted and may
 *   report either orientation).
 * - The former portrait-locked phone behaviour is gone; entering Landscape Studio is a no-op
 *   because the app is already landscape.
 */
object TabletOrientationPolicy {
    const val TABLET_MIN_SMALLEST_WIDTH_DP = 600

    @JvmStatic
    fun isTabletOrUnfolded(smallestScreenWidthDp: Int): Boolean {
        return smallestScreenWidthDp >= TABLET_MIN_SMALLEST_WIDTH_DP
    }

    @JvmStatic
    fun defaultOrientationFor(smallestScreenWidthDp: Int): Int {
        return defaultOrientationFor(smallestScreenWidthDp, null)
    }

    @JvmStatic
    fun defaultOrientationFor(smallestScreenWidthDp: Int, formFactor: String?): Int {
        // MELUNE now runs landscape-first on every form factor: phones included.
        // Phones previously followed the system auto-rotate setting, which left them
        // in the tall single-column layout that never matched the desktop shell.
        if (formFactor == DeviceFormFactorDetector.FORM_TV) {
            return ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
        }
        if (formFactor == DeviceFormFactorDetector.FORM_CAR) {
            return ActivityInfo.SCREEN_ORIENTATION_FULL_USER
        }
        return ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
    }

    @JvmStatic
    fun exitLandscapeStageOrientationFor(smallestScreenWidthDp: Int): Int {
        return defaultOrientationFor(smallestScreenWidthDp)
    }

    /** True when the device should be allowed to rotate into landscape freely. */
    @JvmStatic
    fun allowsLandscapeRotation(smallestScreenWidthDp: Int): Boolean = true

    @JvmStatic
    fun willRotationChange(
        currentIsLandscape: Boolean,
        targetLandscape: Boolean,
        smallestScreenWidthDp: Int,
    ): Boolean {
        return if (targetLandscape) {
            !currentIsLandscape
        } else {
            // The app is landscape-first now: leaving the landscape stage re-applies
            // SENSOR_LANDSCAPE, so nothing ever rotates back to portrait.
            false
        }
    }
}
