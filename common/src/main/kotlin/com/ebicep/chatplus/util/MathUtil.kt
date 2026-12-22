package com.ebicep.chatplus.util

import kotlin.math.max
import kotlin.math.min

/**
 * Replacements for `MathUtil.clamp`, which was removed in 26.4.
 *
 * `Math.clamp` and `coerceIn` throw when `min > max`, which happens here for empty tab lists and small windows, so
 * these keep the old behaviour instead.
 */
object MathUtil {

    /** Returns [max] when `min > max`. */
    fun clamp(value: Int, min: Int, max: Int): Int = min(max(value, min), max)

    /** Returns [min] when `value < min`, even if `min > max`. */
    fun clamp(value: Float, min: Float, max: Float): Float = if (value < min) min else min(value, max)

    /** Returns [min] when `value < min`, even if `min > max`. */
    fun clamp(value: Double, min: Double, max: Double): Double = if (value < min) min else min(value, max)

}
