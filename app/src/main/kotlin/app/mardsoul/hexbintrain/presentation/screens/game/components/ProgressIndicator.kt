/*
 * Copyright 2022 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * Modified by MarDSoul for supporting vertical indicator.
 * Sources:
 * androidx.compose.material3/ProgressIndicator.kt,
 * androidx.compose.material3.internal/AccessibilityUtil.kt,
 * androidx.compose.material3.tokens/LinearProgressIndicatorTokens.kt
 */

package app.mardsoul.hexbintrain.presentation.screens.game.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.ProgressIndicatorDefaults.drawStopIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.layout.layout
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.offset
import androidx.compose.ui.util.fastCoerceAtMost
import androidx.compose.ui.util.fastCoerceIn
import kotlin.math.abs
import kotlin.math.min
import androidx.compose.material3.LinearProgressIndicator as MaterialLinearProgressIndicator

/**
 * [Material Design determinate linear progress
 * indicator](https://m3.material.io/components/progress-indicators/overview)
 *
 * Progress indicators express an unspecified wait time or display the duration of a process.
 *
 * ![Linear progress indicator
 * image](https://firebasestorage.googleapis.com/v0/b/design-spec/o/projects%2Fgoogle-material-3%2Fimages%2Flqdiyyvh-1P-progress-indicator-configurations.png?alt=media)
 *
 * By default there is no animation between [progress] values. You can use
 * [ProgressIndicatorDefaults.ProgressAnimationSpec] as the default recommended
 * [androidx.compose.animation.core.AnimationSpec] when animating progress, such as in the following
 * example:
 *
 * @sample androidx.compose.material3.samples.LinearProgressIndicatorSample
 * @param progress the progress of this progress indicator, where 0.0 represents no progress and 1.0
 *   represents full progress. Values outside of this range are coerced into the range.
 * @param modifier the [Modifier] to be applied to this progress indicator
 * @param color color of this progress indicator
 * @param trackColor color of the track behind the indicator, visible when the progress has not
 *   reached the area of the overall indicator yet
 * @param strokeCap stroke cap to use for the ends of this progress indicator
 * @param gapSize size of the gap between the progress indicator and the track
 * @param drawStopIndicator lambda that will be called to draw the stop indicator. Note that a
 *   custom indicator implementation should also handle RTL layouts.
 * @param isVertical can draw vertical indicator
 */
@Composable
fun LinearProgressIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.linearColor,
    trackColor: Color = ProgressIndicatorDefaults.linearTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
    gapSize: Dp = ProgressIndicatorDefaults.LinearIndicatorTrackGapSize,
    drawStopIndicator: (DrawScope.() -> Unit)? = null,
    isVertical: Boolean = false,
) = if (isVertical) {
    LinearVerticalProgressIndicator(
        progress = progress,
        modifier = modifier,
        color = color,
        trackColor = trackColor,
        strokeCap = strokeCap,
        gapSize = gapSize,
        drawStopIndicator = drawStopIndicator ?: {
            drawVerticalStopIndicator(
                drawScope = this,
                stopSize = ProgressIndicatorDefaults.LinearTrackStopIndicatorSize,
                color = color,
                strokeCap = strokeCap,
            )
        }
    )
} else {
    //original function from androidx.compose.material3/ProgressIndicator.kt
    MaterialLinearProgressIndicator(
        progress = progress,
        modifier = modifier,
        color = color,
        trackColor = trackColor,
        strokeCap = strokeCap,
        gapSize = gapSize,
        drawStopIndicator = drawStopIndicator ?: {
            drawStopIndicator(
                drawScope = this,
                stopSize = ProgressIndicatorDefaults.LinearTrackStopIndicatorSize,
                color = color,
                strokeCap = strokeCap,
            )
        }
    )
}

@Composable
private fun LinearVerticalProgressIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.linearColor,
    trackColor: Color = ProgressIndicatorDefaults.linearTrackColor,
    strokeCap: StrokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
    gapSize: Dp = ProgressIndicatorDefaults.LinearIndicatorTrackGapSize,
    drawStopIndicator: DrawScope.() -> Unit = {
    },
) {
    val coercedProgress = { progress().fastCoerceIn(0f, 1f) }
    Canvas(
        modifier
            .then(IncreaseHorizontalSemanticsBounds)
            .semantics(mergeDescendants = true) {
                // Check for NaN, as the ProgressBarRangeInfo will throw an exception.
                progressBarRangeInfo =
                    ProgressBarRangeInfo(coercedProgress().takeUnless { it.isNaN() } ?: 0f, 0f..1f)
            }
            .size(LinearVerticalIndicatorWidth, LinearVerticalIndicatorHeight)
    ) {
        val strokeWidth = size.width
        val adjustedGapSize =
            if (strokeCap == StrokeCap.Butt || size.width > size.height) {
                gapSize
            } else {
                gapSize + strokeWidth.toDp()
            }
        val gapSizeFraction = adjustedGapSize / size.height.toDp()
        val currentCoercedProgress = coercedProgress()

        // track
        val trackStartFraction =
            currentCoercedProgress + min(currentCoercedProgress, gapSizeFraction)
        if (trackStartFraction <= 1f) {
            drawVerticalLinearIndicator(trackStartFraction, 1f, trackColor, strokeWidth, strokeCap)
        }
        // indicator
        drawVerticalLinearIndicator(0f, currentCoercedProgress, color, strokeWidth, strokeCap)
        // stop
        drawStopIndicator(this)
    }
}

private fun DrawScope.drawVerticalLinearIndicator(
    startFraction: Float,
    endFraction: Float,
    color: Color,
    strokeWidth: Float,
    strokeCap: StrokeCap,
) {
    val width = size.width
    val height = size.height
    // Start drawing from the horizontal center of the stroke
    val xOffset = width / 2

    val barStart = (1F - endFraction) * height
    val barEnd = (1F - startFraction) * height

    // if there isn't enough space to draw the stroke caps, fall back to StrokeCap.Butt
    if (strokeCap == StrokeCap.Butt || width > height) {
        // Progress line
        drawLine(color, Offset(xOffset, barStart), Offset(xOffset, barEnd), strokeWidth)
    } else {
        // need to adjust barStart and barEnd for the stroke caps
        val strokeCapOffset = strokeWidth / 2
        val adjustedBarStart = barStart.fastCoerceIn(strokeCapOffset, height - strokeCapOffset)
        val adjustedBarEnd = barEnd.fastCoerceIn(strokeCapOffset, height - strokeCapOffset)

        if (abs(endFraction - startFraction) > 0) {
            // Progress line
            drawLine(
                color,
                Offset(xOffset, adjustedBarStart),
                Offset(xOffset, adjustedBarEnd),
                strokeWidth,
                strokeCap,
            )
        }
    }
}

/**
 * Draws the stop indicator at the end of the track in the vertical ProgressIndicator.
 *
 * @param drawScope the [DrawScope]
 * @param stopSize size of this stop indicator, it cannot be bigger than the track's width
 * @param color color of this stop indicator
 * @param strokeCap stroke cap to use for the ends of this stop indicator
 */
private fun drawVerticalStopIndicator(
    drawScope: DrawScope,
    stopSize: Dp,
    color: Color,
    strokeCap: StrokeCap,
) {

    // Draws a circle or a square indicator according to the provided Cap.
    fun DrawScope.drawIndicator(adjustedStopSize: Float, stopOffset: Float) {
        if (strokeCap == StrokeCap.Round) {
            drawCircle(
                color = color,
                radius = adjustedStopSize / 2f,
                center =
                    Offset(
                        x = size.width / 2f,
                        y = size.height - (adjustedStopSize / 2f) - stopOffset,
                    ),
            )
        } else {
            drawRect(
                color = color,
                topLeft =
                    Offset(
                        x = (size.width - adjustedStopSize) / 2f,
                        y = size.height - adjustedStopSize - stopOffset,
                    ),
                size = Size(width = adjustedStopSize, height = adjustedStopSize),
            )
        }
    }

    with(drawScope) {
        val adjustedStopSize =
            min(stopSize.toPx(), size.width) // Stop can't be bigger than track
        // The limit to prevent excessive padding when dealing with large progress height.
        val maxStopOffset = StopIndicatorTrailingSpace.toPx()
        // Offset from end.
        val stopOffset = ((size.height - adjustedStopSize) / 2).fastCoerceAtMost(maxStopOffset)
        drawIndicator(adjustedStopSize, stopOffset)
    }
}

private val LinearVerticalIndicatorWidth: Dp
    get() = 4.dp
private val LinearVerticalIndicatorHeight: Dp
    get() = 240.dp

// copy from androidx.compose.material3.tokens/LinearProgressIndicatorTokens.kt
private val HorizontalSemanticsBoundsPadding: Dp
    get() = 10.dp
private val StopIndicatorTrailingSpace
    get() = 6.dp

// copy from androidx.compose.material3.tokens/LinearProgressIndicatorTokens.kt
/**
 * Increases the semantics bounds horizontally by [HorizontalSemanticsBoundsPadding] in order to
 * meet the TalkBack box minimum size while preserving the visual appearance.
 */
private val IncreaseHorizontalSemanticsBounds: Modifier =
    Modifier
        .layout { measurable, constraints ->
            val paddingPx = HorizontalSemanticsBoundsPadding.roundToPx()
            // We need to add horizontal padding to the semantics bounds in order to meet
            // screenreader green box minimum size, but we also want to
            // preserve a visual appearance and layout size below that minimum
            // in order to maintain backwards compatibility. This custom
            // layout effectively implements "negative padding".
            val newConstraint = constraints.offset(paddingPx * 2, 0)
            val placeable = measurable.measure(newConstraint)

            // But when actually placing the placeable, create the layout without additional
            // space. Place the placeable where it would've been without any extra padding.
            val height = placeable.height
            val width = placeable.width - paddingPx * 2
            layout(width, height) { placeable.place(-paddingPx, 0) }
        }
        .semantics(mergeDescendants = true) {}
        .padding(horizontal = HorizontalSemanticsBoundsPadding)