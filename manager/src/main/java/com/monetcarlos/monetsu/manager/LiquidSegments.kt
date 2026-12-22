package com.monetcarlos.monetsu.manager

import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.*
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kyant.shapes.Capsule
import com.monetcarlos.monetsu.manager.glass.ControlMaterial
import com.monetcarlos.monetsu.manager.glass.DampedDragAnimation
import com.monetcarlos.monetsu.manager.glass.controlLens
import com.monetcarlos.monetsu.manager.glass.liftedSegmentContent
import kotlin.math.abs
import kotlin.math.roundToInt

private const val SegmentPressedScale = 1.25f

// Position and velocity are measured in segments and segments/second. A flick
// can tip the balance near a boundary, but can never skip a whole extra option.
internal fun segmentDestination(position: Float, velocity: Float, last: Int): Int =
    (position + (velocity * .075f).coerceIn(-.42f, .42f)).roundToInt().coerceIn(0, last)

@Composable internal fun LiquidSegments(
    labels: List<String>, index: Int, onChange: (Int) -> Unit
) {
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val count = labels.size
    if (count == 0) return
    val scope = rememberCoroutineScope()
    val animate = scope.coroutineContext[MotionDurationScale]?.scaleFactor != 0f
    val current by rememberUpdatedState(index)
    val change by rememberUpdatedState(onChange)
    val motion = remember(scope, count, animate) {
        DampedDragAnimation(
            animationScope = scope,
            initialValue = index.toFloat(),
            valueRange = 0f..(count - 1f),
            visibilityThreshold = .001f,
            initialScale = 1f,
            pressedScale = if (animate) SegmentPressedScale else 1f,
        )
    }
    var pressed by remember { mutableStateOf<Int?>(null) }
    LaunchedEffect(motion, index, pressed) {
        val touch = pressed
        when {
            touch != null -> {
                motion.press()
                if (motion.targetValue != touch.toFloat()) motion.updateValue(touch.toFloat())
            }
            motion.targetValue != index.toFloat() -> motion.animateToValue(index.toFloat())
            else -> motion.release()
        }
    }
    Box(Modifier.fillMaxWidth().heightIn(min = 48.dp).selectableGroup(), contentAlignment = Alignment.CenterStart) {
        val light = !isSystemInDarkTheme()
        val trackColor = Color(0xFF787880).copy(if (light) .12f else .30f)
        Box(Modifier.matchParentSize().background(trackColor, Capsule()))
        Box(Modifier.matchParentSize().padding(4.dp), contentAlignment = Alignment.CenterStart) {
            Box(Modifier.fillMaxHeight().fillMaxWidth(1f / count)
                .graphicsLayer {
                    translationX = size.width * motion.value * if (rtl) -1f else 1f
                }
                .controlLens(motion, ControlMaterial.Segment,
                    restingColor = if (light) Color.White else Color(0xFF525257)))
        }
        // Separate stationary hit targets from the glass so the target never
        // moves out from under a finger, keyboard focus or TalkBack.
        Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp)
            .liftedSegmentContent(motion, count, rtl)
            .pointerInput(motion, rtl) {
                val tracker = VelocityTracker()
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    val step = size.width.toFloat() / count
                    val direction = if (rtl) -1f else 1f
                    val x = if (rtl) size.width - down.position.x else down.position.x
                    val start = (x / step).toInt().coerceIn(0, count - 1)
                    val anchor = if (start == current) motion.value else start.toFloat()
                    pressed = start
                    tracker.resetTracking()
                    tracker.addPosition(down.uptimeMillis, down.position)
                    try {
                        val first = awaitHorizontalTouchSlopOrCancellation(down.id) { event, _ -> event.consume() }
                            ?: return@awaitEachGesture
                        var position = anchor
                        fun move(event: PointerInputChange) {
                            tracker.addPosition(event.uptimeMillis, event.position)
                            position = (anchor + direction * (event.position.x - down.position.x) / step)
                                .coerceIn(0f, count - 1f)
                            motion.updateValue(position)
                            event.consume()
                        }
                        move(first)
                        if (horizontalDrag(first.id, ::move)) {
                            val releaseSpeed = direction * tracker.calculateVelocity().x / step
                            val destination = segmentDestination(position, releaseSpeed, count - 1)
                            if (destination != current) change(destination)
                        }
                    } finally {
                        pressed = null
                    }
                }
            }) {
            labels.forEachIndexed { i, label ->
                Box(Modifier.weight(1f).heightIn(min = 48.dp)
                    .selectable(selected = index == i, role = Role.Tab, interactionSource = null, indication = null,
                        onClick = { if (i != index) change(i) }), contentAlignment = Alignment.Center) {
                    val emphasis = (1f - abs(motion.value - i)).coerceIn(0f, 1f)
                    val accent = if (light) Color(0xFF0061CC) else Color(0xFFA3D8FF)
                    BasicText(label, Modifier.padding(horizontal = 4.dp, vertical = 6.dp),
                        maxLines = 2, overflow = TextOverflow.Ellipsis, style = TextStyle(
                            fontSize = 15.sp, lineHeight = 18.sp, textAlign = TextAlign.Center,
                            color = androidx.compose.ui.graphics.lerp(ink(), accent, emphasis),
                            fontWeight = FontWeight.SemiBold))
                }
            }
        }
    }
}

@Composable internal fun SegmentContent(
    index: Int, modifier: Modifier = Modifier, content: @Composable (Int) -> Unit
) {
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    AnimatedContent(index, modifier, transitionSpec = {
        val direction = if ((targetState > initialState) != rtl) 1 else -1
        (fadeIn(tween(160)) + slideInHorizontally(spring(1f, 550f)) { direction * it / 24 }) togetherWith
            (fadeOut(tween(100)) + slideOutHorizontally(tween(150)) { -direction * it / 24 })
    }, label = "分段内容") { content(it) }
}
