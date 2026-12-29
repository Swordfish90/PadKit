/*
 * Copyright (c) Jam.gg 2024.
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

package gg.padkit.layouts.radial.secondarydials

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import gg.padkit.geometry.AngularButtonGeometry
import gg.padkit.utils.GeometryUtils

internal object LayoutRadialSecondaryDialGeometry {
    fun findSecondaryDialBounds(
        properties: LayoutRadialSecondaryDialProperties,
        primaryDialSize: Float,
        baseSecondaryDialSize: Float,
        primaryCenter: Offset,
    ): Rect {
        val diameter = baseSecondaryDialSize * properties.scale
        val radius = 0.5f * (primaryDialSize + diameter) + properties.distance * diameter
        val offset = Offset(properties.offset.x, -properties.offset.y) * diameter
        return AngularButtonGeometry
            .bounds(
                angle = properties.positionInDegrees,
                spread = (properties.angularButton?.spread ?: 0f),
                radius = radius,
                endRadius = diameter / 2f,
            )
            .translate(primaryCenter + offset)
    }

    /** Returns the Rect representing the whole layout with the primary dial centered in 0,0. */
    fun findLayoutRectRelativeToPrimaryDial(
        secondaryDialMeasurablesParentData: List<LayoutRadialSecondaryDialProperties>,
        secondaryDialBaseScale: Float,
    ): Rect {
        val secondaryDialsRectangles =
            secondaryDialMeasurablesParentData
                .map { parentData ->
                    findSecondaryDialBounds(parentData, 1f, secondaryDialBaseScale, Offset.Zero)
                }

        val primaryRect = Rect(-0.5f, -0.5f, +0.5f, +0.5f)
        return GeometryUtils.mergeRectangles(listOf(primaryRect) + secondaryDialsRectangles)
    }
}
