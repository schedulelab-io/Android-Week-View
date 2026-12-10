package com.alamkanak.weekview

import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.roundToInt

internal data class OriginDayOffset(val daysFromOrigin: Int, val isPartiallyScrolled: Boolean)

private const val WHOLE_DAY_TOLERANCE = 0.001f

/**
 * How many days the first visible date lies from today, and whether a further day is partly in view.
 *
 * An origin resting on a day is a whole number of day widths, but in floats that division can land
 * a hair short of the whole number, which rounded up would start the range a day early.
 */
internal fun originDayOffset(originX: Float, dayWidth: Float): OriginDayOffset {
    val days = originX / dayWidth
    val nearestWholeDay = days.roundToInt()
    if (abs(days - nearestWholeDay) < WHOLE_DAY_TOLERANCE) {
        return OriginDayOffset(daysFromOrigin = -nearestWholeDay, isPartiallyScrolled = false)
    }
    return OriginDayOffset(daysFromOrigin = -ceil(days).toInt(), isPartiallyScrolled = true)
}
