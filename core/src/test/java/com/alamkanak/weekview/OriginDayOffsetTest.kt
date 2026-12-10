package com.alamkanak.weekview

import org.junit.Assert.assertEquals
import org.junit.Test

class OriginDayOffsetTest {

    @Test
    fun anOriginRestingOnADayStartsOnThatDay() {
        val dayWidth = 150.1f
        val originX = 15 * dayWidth * -1f

        assertEquals(OriginDayOffset(daysFromOrigin = 15, isPartiallyScrolled = false), originDayOffset(originX, dayWidth))
    }

    @Test
    fun anOriginPartWayIntoADayAlsoShowsTheNextOne() {
        val dayWidth = 150.1f
        val originX = (15 * dayWidth + dayWidth / 2) * -1f

        assertEquals(OriginDayOffset(daysFromOrigin = 15, isPartiallyScrolled = true), originDayOffset(originX, dayWidth))
    }

    @Test
    fun anOriginAtTodayStartsToday() {
        assertEquals(OriginDayOffset(daysFromOrigin = 0, isPartiallyScrolled = false), originDayOffset(0f, 150.1f))
    }
}
