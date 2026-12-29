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

import androidx.compose.foundation.layout.LayoutScopeMarker
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.ParentDataModifier
import androidx.compose.ui.unit.Density
import gg.padkit.PadKitScope

/**
 * A scope for composables that can be placed in a circle around a central composable.
 *
 * @see gg.padkit.layouts.radial.LayoutRadial
 */
@LayoutScopeMarker
class LayoutRadialSecondaryDialsScope internal constructor(
    internal val padKitScope: PadKitScope,
) {
    /**
     * Sets the position of the composable in the circle, in degrees.
     *
     * @param angleInDegrees The angle in degrees, where 0 is to the right, 90 is up, 180 is to
     * the left, and 270 is down.
     */
    fun Modifier.radialPosition(angleInDegrees: Float): Modifier {
        return this.then(LayoutRadialSecondaryDialPositionModifier(angleInDegrees))
    }

    /**
     * Sets the scale of the composable relative to the other secondary dials.
     *
     * @param scale The scale of the composable.
     */
    fun Modifier.radialScale(scale: Float): Modifier {
        return this.then(LayoutRadialSecondaryDialScaleModifier(scale))
    }

    /**
     * Moves the composable along its radial direction.
     *
     * @param distance Distance in scaled secondary dial diameters. Positive values move outward.
     */
    fun Modifier.radialDistance(distance: Float): Modifier {
        return this.then(RadialDistanceModifier(distance))
    }

    /**
     * Offsets the composable in scaled secondary dial diameters.
     *
     * @param x Horizontal offset, positive to the right.
     * @param y Vertical offset, positive upwards.
     */
    fun Modifier.radialOffset(
        x: Float = 0f,
        y: Float = 0f,
    ): Modifier {
        return this.then(RadialOffsetModifier(Offset(x, y)))
    }
}

private class RadialDistanceModifier(private val distance: Float) : ParentDataModifier {
    override fun Density.modifyParentData(parentData: Any?): Any {
        return ((parentData as? LayoutRadialSecondaryDialProperties) ?: LayoutRadialSecondaryDialProperties())
            .copy(distance = distance)
    }
}

private class RadialOffsetModifier(private val offset: Offset) : ParentDataModifier {
    override fun Density.modifyParentData(parentData: Any?): Any {
        return ((parentData as? LayoutRadialSecondaryDialProperties) ?: LayoutRadialSecondaryDialProperties())
            .copy(offset = offset)
    }
}

internal class AngularButtonModifier(private val data: AngularButtonData) : ParentDataModifier {
    override fun Density.modifyParentData(parentData: Any?): Any {
        return ((parentData as? LayoutRadialSecondaryDialProperties) ?: LayoutRadialSecondaryDialProperties()).copy(angularButton = data)
    }
}
