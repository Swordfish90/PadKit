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

package gg.padkit.controls

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gg.padkit.controls.internal.ControlButtonImpl
import gg.padkit.geometry.AngularButtonGeometry
import gg.padkit.handlers.AngularButtonPointerHandler
import gg.padkit.ids.Id
import gg.padkit.layouts.radial.secondarydials.AngularButtonData
import gg.padkit.layouts.radial.secondarydials.AngularButtonModifier
import gg.padkit.layouts.radial.secondarydials.LayoutRadialSecondaryDialsScope
import gg.padkit.ui.DefaultButtonForeground
import gg.padkit.ui.DefaultControlBackground

/**
 * A curved button placed around the primary dial in a radial layout.
 *
 * @param modifier The modifier to be applied to the control.
 * @param id The [Id.Key] to associate with this control.
 * @param spread The angle in degrees between the rounded ends, greater than 0 and at most 180.
 * @param background The background composable, receiving the pressed state and button geometry.
 * @param foreground The foreground composable, receiving the pressed state and button geometry.
 */
@Composable
fun LayoutRadialSecondaryDialsScope.ControlAngularButton(
    modifier: Modifier = Modifier,
    id: Id.Key,
    spread: Float,
    background: @Composable (State<Boolean>, AngularButtonGeometry) -> Unit = { _, geometry ->
        DefaultControlBackground(shape = geometry.toShape())
    },
    foreground: @Composable (State<Boolean>, AngularButtonGeometry) -> Unit = { pressed, geometry ->
        DefaultButtonForeground(pressedState = pressed, scale = 1f, shape = geometry.toShape(inset = 8.dp))
    },
) {
    require(spread > 0f && spread <= 180f) { "spread must be greater than 0 and at most 180 degrees" }
    val angularData = remember(spread) { AngularButtonData(spread) }
    val handler = remember(id, angularData) { AngularButtonPointerHandler(id, angularData) }
    with(padKitScope) {
        ControlButtonImpl(
            modifier = modifier.then(AngularButtonModifier(angularData)),
            id = id,
            handler = handler,
            background = { pressed -> angularData.geometry?.let { background(pressed, it) } },
            foreground = { pressed -> angularData.geometry?.let { foreground(pressed, it) } },
        )
    }
}
