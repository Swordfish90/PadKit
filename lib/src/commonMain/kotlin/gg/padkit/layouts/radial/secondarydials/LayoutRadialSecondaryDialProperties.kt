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

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import gg.padkit.geometry.AngularButtonGeometry

internal data class LayoutRadialSecondaryDialProperties(
    val positionInDegrees: Float = 0f,
    val scale: Float = 1f,
    val angularButton: AngularButtonData? = null,
    val distance: Float = 0f,
    val offset: Offset = Offset.Zero,
)

internal class AngularButtonData(val spread: Float) {
    var geometry: AngularButtonGeometry? by mutableStateOf(null)
}
