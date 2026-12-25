package com.xhd2005.puretone.plugins

import android.content.pm.ActivityInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TabletOrientationPolicyTest {

    @Test
    fun compactPhonesAreLandscapeFirst() {
        assertFalse(TabletOrientationPolicy.isTabletOrUnfolded(360))
        assertFalse(TabletOrientationPolicy.isTabletOrUnfolded(411))
        assertFalse(TabletOrientationPolicy.isTabletOrUnfolded(599))

        assertEquals(
            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE,
            TabletOrientationPolicy.defaultOrientationFor(390),
        )
        assertEquals(
            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE,
            TabletOrientationPolicy.exitLandscapeStageOrientationFor(412),
        )
    }

    @Test
    fun tabletsAndUnfoldedFoldablesAreLandscapeFirst() {
        assertTrue(TabletOrientationPolicy.isTabletOrUnfolded(600))
        assertTrue(TabletOrientationPolicy.isTabletOrUnfolded(720))
        assertTrue(TabletOrientationPolicy.isTabletOrUnfolded(840))

        assertEquals(
            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE,
            TabletOrientationPolicy.defaultOrientationFor(600),
        )
        assertEquals(
            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE,
            TabletOrientationPolicy.defaultOrientationFor(840),
        )
        assertEquals(
            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE,
            TabletOrientationPolicy.exitLandscapeStageOrientationFor(840),
        )
    }

    @Test
    fun rotationChangeDetectionSkipsUnnecessaryCurtainOnLandscapeTablets() {
        // Phone entering landscape studio from portrait -> will rotate
        assertTrue(
            TabletOrientationPolicy.willRotationChange(
                currentIsLandscape = false,
                targetLandscape = true,
                smallestScreenWidthDp = 390,
            ),
        )
        // Phone exiting landscape studio now returns FULL_USER -> keeps physical landscape, no forced rotation
        assertFalse(
            TabletOrientationPolicy.willRotationChange(
                currentIsLandscape = true,
                targetLandscape = false,
                smallestScreenWidthDp = 390,
            ),
        )
        // Tablet already in landscape exiting landscape studio -> stays FULL_USER landscape -> NO forced rotation!
        assertFalse(
            TabletOrientationPolicy.willRotationChange(
                currentIsLandscape = true,
                targetLandscape = false,
                smallestScreenWidthDp = 820,
            ),
        )
        // Tablet in portrait entering landscape studio -> rotates to landscape
        assertTrue(
            TabletOrientationPolicy.willRotationChange(
                currentIsLandscape = false,
                targetLandscape = true,
                smallestScreenWidthDp = 820,
            ),
        )
    }
}
