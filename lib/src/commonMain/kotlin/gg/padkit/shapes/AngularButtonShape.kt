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
package gg.padkit.shapes

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import gg.padkit.geometry.AngularButtonGeometry
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal class AngularButtonShape(
    private val geometry: AngularButtonGeometry,
    private val insetFraction: Float = 0f,
    private val insetDp: Dp = Dp.Unspecified,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val (unit, origin) = geometry.scaled(size)
        val radius = geometry.radiusInDiameters * unit
        val inset =
            if (insetDp == Dp.Unspecified) {
                unit * insetFraction
            } else {
                with(density) { insetDp.toPx() }
            }

        val endRadius = unit / 2f - inset
        if (endRadius <= 0f) return Outline.Generic(Path())
        val start = -geometry.angleInDegrees - geometry.spread / 2f
        val path = Path()
        path.arcTo(
            circle(origin, radius + endRadius),
            start,
            geometry.spread,
            true,
        )
        path.arcTo(
            circle(center(origin, radius, start + geometry.spread), endRadius),
            start + geometry.spread,
            180f,
            false,
        )
        path.arcTo(
            circle(origin, radius - endRadius),
            start + geometry.spread,
            -geometry.spread,
            false,
        )
        path.arcTo(
            circle(center(origin, radius, start), endRadius),
            start + 180f,
            180f,
            false,
        )
        path.close()
        return Outline.Generic(path)
    }

    private fun circle(
        center: Offset,
        radius: Float,
    ): Rect {
        return Rect(center = center, radius = radius)
    }

    private fun center(
        origin: Offset,
        radius: Float,
        degrees: Float,
    ): Offset {
        val radians = degrees * PI.toFloat() / 180f
        return origin + Offset(cos(radians), sin(radians)) * radius
    }
}
