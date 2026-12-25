package com.xhd2005.puretone.plugins

import android.content.pm.ActivityInfo

/**
 * Adaptive screen orientation policy for phones vs. Android tablets & unfolded foldables.
 * - Compact phones (smallestScreenWidthDp < 600dp) follow the system auto-rotate setting through
 *   SCREEN_ORIENTATION_FULL_USER, so users can rotate into landscape and get the wide shell
 *   (same desktop-style sidebar layout as on tablets / desktop builds) whenever they turn the phone.
 * - Tablets & unfolded foldables (smallestScreenWidthDp >= 600dp) use SCREEN_ORIENTATION_FULL_USER
 *   so users can freely rotate between landscape and portrait respecting their system auto-rotate setting.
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
        if (formFactor == DeviceFormFactorDetector.FORM_TV) {
            return ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
        }
        if (formFactor == DeviceFormFactorDetector.FORM_CAR) {
            return ActivityInfo.SCREEN_ORIENTATION_FULL_USER
        }
        return ActivityInfo.SCREEN_ORIENTATION_FULL_USER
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
            // Exiting landscape stage now returns to FULL_USER on every form factor, so a phone that is
            // already physically landscape keeps its orientation instead of being snapped back to portrait.
            false
        }
    }
}
