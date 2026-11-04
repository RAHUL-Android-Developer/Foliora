package com.example.pdfreader.presentation.screen.reader.components

import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateCentroid
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChanged
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import kotlin.math.abs

const val MIN_ZOOM = 1f
const val MAX_ZOOM = 4f

private const val MODE_UNDECIDED = 0
private const val MODE_HANDOFF = 1   // PageCurl handle karega
private const val MODE_HANDLE = 2    // hum handle karenge (pan/zoom)

private fun clampOffset(offset: Offset, scale: Float, size: IntSize): Offset {
    val maxX = size.width * (scale - 1f) / 2f
    val maxY = size.height * (scale - 1f) / 2f
    return Offset(
        offset.x.coerceIn(-maxX, maxX),
        offset.y.coerceIn(-maxY, maxY)
    )
}

/**
 * - 1x par ek ungli: PageCurl swipe chalega
 * - 2 ungli: pinch zoom
 * - zoomed + ek ungli: pan
 * - zoomed + edge ke paas bahar ki taraf swipe: ek hi swipe mein page palatta hai
 *
 * Decision gesture ki shuruaat mein hi hota hai, kyunki PageCurl ko
 * pehli movement unconsumed chahiye.
 */
@Composable
fun ZoomablePage(
    scale: Float,
    onScaleChange: (Float) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    var offset by remember { mutableStateOf(Offset.Zero) }
    var size by remember { mutableStateOf(IntSize.Zero) }

    val currentScale by rememberUpdatedState(scale)
    val currentOnScaleChange by rememberUpdatedState(onScaleChange)

    LaunchedEffect(scale, size) {
        offset = if (scale <= 1f) Offset.Zero else clampOffset(offset, scale, size)
    }

    Box(
        modifier = modifier
            .onSizeChanged { size = it }
            .clipToBounds()
            .pointerInput(Unit) {
                val touchSlop = viewConfiguration.touchSlop
                val edgeTolerance = 40.dp.toPx()

                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false, pass = PointerEventPass.Initial)

                    // 1x par hum kuch nahi karte (ek ungli), do ungli aayi to zoom shuru
                    var mode = MODE_UNDECIDED
                    var accumulated = Offset.Zero

                    do {
                        val event = awaitPointerEvent(PointerEventPass.Initial)
                        val pressedCount = event.changes.count { it.pressed }
                        var pan = event.calculatePan()

                        if (mode == MODE_HANDOFF) continue

                        if (pressedCount >= 2) {
                            mode = MODE_HANDLE
                        } else if (mode == MODE_UNDECIDED) {
                            if (currentScale <= 1.01f) {
                                // zoom nahi hai: ek ungli PageCurl ki
                                mode = MODE_HANDOFF
                                continue
                            }

                            accumulated += pan
                            if (accumulated.getDistance() < touchSlop) continue

                            val maxX = size.width * (currentScale - 1f) / 2f
                            val atLeftEdge = offset.x >= maxX - edgeTolerance
                            val atRightEdge = offset.x <= -maxX + edgeTolerance
                            val horizontal = abs(accumulated.x) > abs(accumulated.y)

                            mode = if (horizontal &&
                                ((accumulated.x > 0 && atLeftEdge) ||
                                        (accumulated.x < 0 && atRightEdge))
                            ) {
                                MODE_HANDOFF
                            } else {
                                // ab tak jama hui movement bhi pan mein lagao
                                pan = accumulated
                                MODE_HANDLE
                            }

                            if (mode == MODE_HANDOFF) continue
                        }

                        if (mode == MODE_HANDLE) {
                            val zoom = event.calculateZoom()
                            val centroid = event.calculateCentroid(useCurrent = true)

                            val oldScale = currentScale
                            val newScale = (oldScale * zoom).coerceIn(MIN_ZOOM, MAX_ZOOM)

                            if (newScale <= 1f) {
                                offset = Offset.Zero
                            } else {
                                val center = Offset(size.width / 2f, size.height / 2f)
                                val focus =
                                    if (centroid.x.isFinite() && centroid.y.isFinite())
                                        centroid - center
                                    else Offset.Zero
                                val zoomed = focus - (focus - offset) * (newScale / oldScale)
                                offset = clampOffset(zoomed + pan, newScale, size)
                            }

                            if (newScale != oldScale) currentOnScaleChange(newScale)

                            event.changes.forEach {
                                if (it.positionChanged()) it.consume()
                            }
                        }
                    } while (event.changes.any { it.pressed })
                }
            }
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationX = offset.x
                translationY = offset.y
            }
    ) {
        content()
    }
}