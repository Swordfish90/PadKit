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

import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp

/** Geometry used to draw a control within its full layout bounds. */
interface ControlGeometry {
    /**
     * Creates a shape inset by a fraction of the control's original thickness on each side.
     * Draw inset and non-inset shapes in the same bounds to keep their geometry aligned.
     * [inset] must be at least zero and less than 0.5.
     */
    fun toShape(inset: Float = 0f): Shape

    /**
     * Creates a shape inset by [inset] on each side, resolved using the outline's density.
     * Draw inset and non-inset shapes in the same bounds to keep their geometry aligned.
     * The shape is empty if the inset reaches half the control thickness.
     * [inset] must be finite and non-negative.
     */
    fun toShape(inset: Dp): Shape
}
