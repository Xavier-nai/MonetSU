package com.monetcarlos.monetsu.manager.glass

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DockLensTest {
    @Test fun defaultIphoneProportionsAndLensSpacing() {
        assertEquals(1f, DockSpec.scale(402f), 0f)
        assertEquals(274f, DockSpec.width(3), 0f)
        assertEquals(188f, DockSpec.width(2), 0f)
        val dock = DockGeometry(822, 3f, 3, false)
        assertEquals(62 * 3, dock.barHeight)
        assertEquals(54 * 3, dock.lensHeight)
        assertEquals(290, dock.lensWidth)
        assertEquals(12f, dock.lensLeft(0f, 0f), .01f)
        assertEquals(254f, dock.offset(2f, 0f), .01f)
        assertEquals(12f, dock.lensTop(0f), .01f)
    }

    @Test fun responsiveDockKeepsButtonsUsableAndBoundsLandscapeWidth() {
        for (width in listOf(280f, 320f, 360f, 369.23f, 402f, 430f, 820f)) {
            val scale = DockSpec.scale(width)
            assertTrue(DockSpec.BarHeight * scale >= 48f)
            assertTrue(DockSpec.width(3) * scale <= width)
            assertTrue(DockSpec.width(3) * scale <= 302f)
            if (width in 360f..430f) assertEquals(274f / 402f, DockSpec.width(3) * scale / width, .001f)
            for (count in 1..3) {
                val density = 3.25f * scale
                val px = (DockSpec.width(count) * density).toInt()
                val dock = DockGeometry(px, density, count, false)
                for (index in 0 until count) {
                    val centre = px * .5f + dock.offset(index.toFloat(), 0f)
                    assertEquals(index, dock.indexAt(centre, 0f))
                }
            }
        }
    }

    @Test fun refractionIsOffAtRestAndReversesBetweenBackgroundAndArtwork() {
        for (density in listOf(1f, 2.625f, 3.25f)) {
            for (warp in DockWarp.entries) {
                assertEquals(0f, warp.shiftPx(density, 0f), 0f)
                val full = warp.shiftPx(density, 1f)
                assertEquals(if (warp == DockWarp.Artwork) -8.75f else 4.5f, full / density, .001f)
                assertEquals(full / 2, warp.shiftPx(density, .5f), .001f)
                assertEquals(full, warp.shiftPx(density, 1.01f), .001f)
            }
        }
    }

    @Test fun liftedBackdropAndArtworkHaveIndependentDepths() {
        assertEquals(11.2f, DockWarp.Artwork.heightDp, .001f)
        assertEquals(36f, DockWarp.Backdrop.heightDp, .001f)
    }

    @Test fun hiddenAndReorderedTabsPreserveHitTargets() {
        for (count in 1..5) for (rtl in listOf(false, true)) {
            val width = minOf(1080, maxOf(96, count * 88) * 3)
            val dock = DockGeometry(width, 3f, count, rtl)
            for (lift in listOf(0f, .5f, 1f)) for (index in 0 until count) {
                val x = dock.lensLeft(index.toFloat(), lift) + dock.lensWidth * dock.lensScaleX(lift) / 2
                assertEquals(index, dock.indexAt(x, lift))
                assertEquals(index.toFloat(), dock.dragPosition(index, 0f, lift), .001f)
            }
        }
    }

    @Test fun flicksSettleOnAnExistingSegment() {
        fun pick(position: Float, speed: Float) =
            com.monetcarlos.monetsu.manager.segmentDestination(position, speed, 2)
        assertEquals(0, pick(0f, -15f))
        assertEquals(2, pick(2f, 15f))
        assertEquals(1, pick(.4f, 2f))
        assertEquals(0, pick(.6f, -2f))
        assertEquals(1, pick(1f, 100f))
    }

    @Test fun refractedBarCrossesEightDpInsideTheFullyLiftedLens() {
        for (density in listOf(1f, 2.625f, 3f, 3.25f)) {
            for (width in listOf(300, 352, 432)) {
                val dock = DockGeometry((width * density).toInt(), density, 4, false)
                assertEquals(8f, dock.crossingPx / density, .01f)
            }
        }
    }

    @Test fun restingLensLeavesEqualInsetsAtBothEnds() {
        val dock = DockGeometry(352, 1f, 4, false)
        val radius = dock.lensWidth / 2f
        assertEquals(4f, 176f + dock.offset(0f, 0f) - radius, .5f)
        assertEquals(348f, 176f + dock.offset(3f, 0f) + radius, .5f)
        assertEquals(8, dock.barHeight - dock.lensHeight)
    }

    @Test fun fingerAndLensCentreAgreeAsTheBarSpreads() {
        for (rtl in listOf(true, false)) {
            val dock = DockGeometry(924, 2.625f, 4, rtl)
            for (lift in listOf(0f, .5f, 1f)) {
                for (index in 0..3) {
                    val x = dock.offset(index.toFloat(), lift)
                    assertEquals(index, dock.indexAt(462f + x, lift))
                    val delta = x - dock.offset(1f, lift)
                    assertEquals(index.toFloat(), dock.dragPosition(1, delta, lift), .001f)
                }
            }
        }
    }

    @Test fun dragClampsToFirstAndLastButton() {
        val dock = DockGeometry(320, 1f, 4, false)
        assertEquals(0f, dock.dragPosition(1, -900f, 1f), 0f)
        assertEquals(3f, dock.dragPosition(1, 900f, 1f), 0f)
    }

    @Test fun apertureFollowsTheVisibleLensInBothDirectionsIncludingBetweenTabs() {
        for (rtl in listOf(true, false)) {
            val dock = DockGeometry(924, 2.625f, 4, rtl)
            for (lift in listOf(0f, .5f, 1f)) {
                val halfWidth = dock.lensWidth * dock.lensScaleX(lift) / 2
                val halfHeight = dock.lensHeight * dock.lensScaleY(lift) / 2
                for (i in 0..300) {
                    val position = i / 100f
                    val centreX = dock.lensLeft(position, lift) + halfWidth
                    assertEquals(462f + dock.offset(position, lift), centreX, .501f)
                }
                // Compose rounds the bar and lens to whole pixels before centering.
                assertEquals(dock.barHeight * .5f, dock.lensTop(lift) + halfHeight, .501f)
            }
            assertTrue(dock.lensTop(0f) > 0f)
            assertTrue(dock.lensTop(1f) < 0f)
        }
    }

    @Test fun selectionRemapsBarLuminanceAndPreservesAlpha() {
        for (light in listOf(true, false)) {
            val matrix = dockSelectionMatrix(light)
            val grey = if (light) 252f else 32f
            for (row in 0..2) {
                val o = row * 5
                val sample = (matrix[o] + matrix[o + 1] + matrix[o + 2]) * grey + matrix[o + 4]
                assertEquals(if (light) 233.76f else 9.99f, sample, .05f)
                assertEquals(0f, matrix[o + 3], 0f)
            }
            assertEquals(listOf(0f, 0f, 0f, 1f, 0f), matrix.drop(15))
        }
    }

    @Test fun selectionBoostsChromaOnPhotosIndependentOfLightAndDarkLuminance() {
        for (light in listOf(true, false)) {
            val matrix = dockSelectionMatrix(light)
            fun component(offset: Int) = matrix[offset] * 100 + matrix[offset + 1] * 130 +
                matrix[offset + 2] * 160 + matrix[offset + 4]
            assertEquals(36f, component(5) - component(0), .05f)
            assertEquals(36f, component(10) - component(5), .05f)
        }
    }
}
