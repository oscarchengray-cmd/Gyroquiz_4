package com.example.gyroquiz_4

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.unit.dp
import kotlin.io.path.Path

@Composable
fun fakebutton(
    viewModel: Quizviewmodel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    cornerRadiusDp: Int = 100,
    content: @Composable (isHovered: Boolean) -> Unit
) {
    var rect by remember { mutableStateOf(Rect.Zero) }
    val isHovered = remember(viewModel.cursor, rect) {
        if (rect == Rect.Zero) false else rect.contains(viewModel.cursor)
    }
    val progress = remember { Animatable(0f) }
    LaunchedEffect(isHovered) {
        if (isHovered && enabled) {
            progress.animateTo(1f, tween(1000, easing = LinearEasing))
            onClick()
            progress.snapTo(0f)
        } else {
            progress.snapTo(0f)
        }
    }
    Box(
        modifier = modifier
            .onGloballyPositioned { coords ->
                val pos = coords.positionInWindow()
                rect = Rect(pos.x, pos.y, pos.x + coords.size.width, pos.y + coords.size.height)
            }
            .drawWithCache {
                val path = Path().apply {
                    addRoundRect(
                        RoundRect(
                            Rect(0f, 0f, size.width, size.height),
                            CornerRadius(cornerRadiusDp.dp.toPx())
                        )
                    )
                }
                val pathMeasure = PathMeasure().apply { setPath(path, false) }
                onDrawWithContent {
                    drawContent()
                    if (isHovered && enabled && progress.value > 0f) {
                        val segmentPath = Path()
                        pathMeasure.getSegment(
                            0f,
                            pathMeasure.length * progress.value,
                            segmentPath,
                            true
                        )
                        drawPath(segmentPath,Color.Gray, style = Stroke(width = 5.dp.toPx()))
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        content(isHovered)
    }
}