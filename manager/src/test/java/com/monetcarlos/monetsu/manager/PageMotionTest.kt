package com.monetcarlos.monetsu.manager

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PageMotionTest {
    @Test fun slowSwipeNeedsHalfThePage() {
        assertFalse(backDestination(.49f, 0f, false))
        assertTrue(backDestination(.50f, 0f, false))
    }

    @Test fun flickAndReversalOverrideDistance() {
        assertTrue(backDestination(.11f, 2f, true))
        assertFalse(backDestination(.82f, -1.3f, false))
        assertTrue(backDestination(.4f, .8f, false))
    }
}
