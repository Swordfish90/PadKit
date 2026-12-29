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

package gg.padkit.handlers

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import gg.padkit.anchors.Anchor
import gg.padkit.ids.Id
import gg.padkit.inputstate.InputState

internal class CrossPointerHandler(
    private val directionId: Id.DiscreteDirection,
    private val directions: List<Anchor<Direction>>,
) : PointerHandler {
    enum class Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT,
    }

    override fun isInside(
        position: Offset,
        boundingBoxSize: Size,
    ): Boolean {
        return position.getDistanceSquared() <= 1f
    }

    override fun handle(
        pointers: List<Pointer>,
        inputState: InputState,
        trackedIds: Set<Long>,
        data: Any?,
    ): Result {
        val trackedPointer =
            pointers
                .firstOrNull { trackedIds.contains(it.pointerId) }

        return when {
            pointers.isEmpty() -> {
                Result(
                    inputState.setDiscreteDirection(directionId, Offset.Unspecified),
                    emptySet(),
                )
            }
            trackedPointer != null -> {
                Result(
                    inputState.setDiscreteDirection(
                        directionId,
                        findCloserState(trackedPointer),
                    ),
                    setOf(trackedPointer.pointerId),
                )
            }
            else -> {
                val firstPointer = pointers.first()

                Result(
                    inputState.setDiscreteDirection(directionId, findCloserState(firstPointer)),
                    setOf(firstPointer.pointerId),
                )
            }
        }
    }

    private fun findCloserState(pointer: Pointer): Offset {
        if (isInDeadZone(pointer)) {
            return Offset.Zero
        }

        return directions
            .minBy { it.distance(pointer.position) }
            .let { it.position.copy(y = -it.position.y) }
    }

    private fun isInDeadZone(pointer: Pointer): Boolean {
        return pointer.position.getDistanceSquared() < 0.025
    }
}
