/*
 * Copyright (c) Filippo Scognamiglio 2025.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package gg.padkit.geometry

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import gg.padkit.shapes.AngularButtonShape
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

/**
 * Geometry of a round-ended arc around the primary dial.
 *
 * @param angleInDegrees The direction from the primary dial to the center of the arc, with 90 degrees up.
 * @param spread The angle in degrees between the rounded ends, greater than 0 and at most 180.
 * @param radiusInDiameters The arc radius in button thicknesses, at least 0.5.
 */
data class AngularButtonGeometry(
    val angleInDegrees: Float,
    val spread: Float,
    val radiusInDiameters: Float,
) : ControlGeometry {
    init {
        require(spread > 0f && spread <= 180f)
        require(radiusInDiameters.isFinite() && radiusInDiameters >= 0.5f)
    }

    override fun toShape(inset: Float): Shape {
        require(inset in 0f..<0.5f) { "inset must be at least 0 and less than 0.5" }
        return AngularButtonShape(this, insetFraction = inset)
    }

    override fun toShape(inset: Dp): Shape {
        require(inset.value >= 0f) { "inset must be non-negative" }
        return AngularButtonShape(this, insetDp = inset)
    }

    internal data class Scaled(val diameter: Float, val origin: Offset)

    internal fun scaled(size: Size): Scaled {
        val bounds = bounds(angleInDegrees, spread, radiusInDiameters, 0.5f)
        val unit = minOf(size.width / bounds.width, size.height / bounds.height)
        val origin =
            Offset(
                (size.width - bounds.width * unit) / 2f - bounds.left * unit,
                (size.height - bounds.height * unit) / 2f - bounds.top * unit,
            )
        return Scaled(unit, origin)
    }

    internal fun contains(
        position: Offset,
        size: Size,
    ): Boolean {
        val (unit, origin) = scaled(size)
        val vector = position - origin
        val angle = atan2(vector.y, vector.x) * 180f / PI.toFloat()
        val mid = -angleInDegrees
        val difference = angleDifference(angle, mid)
        val closest = (mid + difference.coerceIn(-spread / 2f, spread / 2f)) * PI.toFloat() / 180f
        val center = origin + Offset(cos(closest), sin(closest)) * (radiusInDiameters * unit)
        return (position - center).getDistanceSquared() <= unit * unit / 4f
    }

    companion object {
        private fun angleDifference(
            angle: Float,
            reference: Float,
        ): Float = (((angle - reference + 180f) % 360f + 360f) % 360f) - 180f

        internal fun bounds(
            angle: Float,
            spread: Float,
            radius: Float,
            endRadius: Float,
        ): Rect {
            val mid = -angle
            val angles = mutableListOf(mid - spread / 2f, mid + spread / 2f)
            for (cardinal in 0..3) {
                val a = cardinal * 90f
                val difference = angleDifference(a, mid)
                if (difference >= -spread / 2f && difference <= spread / 2f) {
                    angles.add(a)
                }
            }
            val points =
                angles.map {
                    val radians = it * PI.toFloat() / 180f
                    Offset(cos(radians) * radius, sin(radians) * radius)
                }
            return Rect(
                points.minOf { it.x } - endRadius,
                points.minOf { it.y } - endRadius,
                points.maxOf { it.x } + endRadius,
                points.maxOf { it.y } + endRadius,
            )
        }
    }
}
