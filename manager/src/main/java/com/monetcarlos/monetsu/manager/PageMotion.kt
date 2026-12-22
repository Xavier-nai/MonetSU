package com.monetcarlos.monetsu.manager

import androidx.activity.compose.PredictiveBackHandler
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.util.VelocityTracker
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import com.kyant.shapes.RoundedRectangle
import androidx.compose.ui.unit.LayoutDirection
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs

// UIKitCore 24B156, _UIFluidParallaxTransitionSettings. Compose uses unit
// mass, so a 0.30 s response becomes (2π / 0.30)². Distance is in page widths.
private const val PageStiffness = 438.65f
private const val Underlap = 1f - .70f

internal fun backDestination(progress: Float, speed: Float, fromEdge: Boolean): Boolean {
    val velocity = if (fromEdge && speed > 1.5f) speed * 4.25f else speed
    // A reversal should cancel even late in a swipe.
    return when {
        velocity < -1f -> false
        velocity > 1.5f -> true
        else -> progress + velocity * .16f >= .5f
    }
}

private class PageMotion(val scope: CoroutineScope, opened: Boolean) {
    var progress by mutableFloatStateOf(if (opened) 0f else 1f)
        private set
    private var flight: Job? = null
    var releaseSpeed = 0f
    var interactive = false

    fun follow(distance: Float) {
        flight?.cancel()
        flight = null
        interactive = true
        progress = distance.coerceIn(0f, 1f)
    }

    fun settle(closing: Boolean, finished: () -> Unit = {}) {
        flight?.cancel()
        val damping = if (interactive) .85f else 1f
        val speed = releaseSpeed.coerceIn(-5f, 5f)
        interactive = false
        releaseSpeed = 0f
        flight = scope.launch {
            val target = if (closing) 1f else 0f
            if (progress != target) {
                animate(progress, target, speed, spring(damping, PageStiffness, .001f)) { value, _ ->
                    progress = value.coerceIn(0f, 1f)
                }
            }
            progress = target
            finished()
        }
    }
}

private fun Modifier.backSwipe(motion: PageMotion, sign: Float, back: () -> Unit) =
    pointerInput(motion, sign) {
        val tracker = VelocityTracker()
        awaitEachGesture {
            val down = awaitFirstDown(requireUnconsumed = false)
            val width = size.width.coerceAtLeast(1).toFloat()
            val x = if (sign > 0f) down.position.x else width - down.position.x
            val fromEdge = x < 32f * density
            var tracking = false
            var start = 0f
            tracker.resetTracking()
            tracker.addPosition(down.uptimeMillis, down.position)
            while (true) {
                // Main pass lets a slider, pager, text selection or pan/zoom win first.
                val e = awaitPointerEvent()
                val p = e.changes.singleOrNull()
                if (p == null || p.id != down.id || p.isConsumed) {
                    if (tracking) motion.settle(false)
                    break
                }
                tracker.addPosition(p.uptimeMillis, p.position)
                if (!p.pressed) {
                    if (tracking) {
                        p.consume()
                        val v = sign * tracker.calculateVelocity().x / width
                        motion.releaseSpeed = v
                        if (backDestination(motion.progress, v, fromEdge)) back()
                        else motion.settle(false)
                    }
                    break
                }
                val delta = p.position - down.position
                val dx = sign * delta.x
                if (!tracking) {
                    if (delta.getDistance() < viewConfiguration.touchSlop) continue
                    if (dx <= abs(delta.y) * 1.25f) break
                    start = motion.progress
                    tracking = true
                }
                p.consume()
                motion.follow(start + dx / width)
            }
        }
    }

// Each translucent activity owns its foreground. Only the page directly
// behind it follows its movement, including when a swipe is cancelled.
private class StackEntry(val taskId: Int, val motion: PageMotion)
private val pages = mutableStateListOf<StackEntry>()

@Composable
internal fun PageUnderlay(taskId: Int, content: @Composable () -> Unit) {
    Underlay(taskId, null, content)
}

@Composable
private fun Underlay(taskId: Int, self: StackEntry?, content: @Composable () -> Unit) {
    val stack = pages.filter { it.taskId == taskId }
    val next = if (self == null) 0 else stack.indexOf(self).let { if (it == -1) stack.size else it + 1 }
    val motion = stack.getOrNull(next)?.motion
    val direction = if (LocalLayoutDirection.current == LayoutDirection.Ltr) 1f else -1f
    val animate = rememberCoroutineScope().coroutineContext[MotionDurationScale]?.scaleFactor != 0f
    Box(Modifier.fillMaxSize().graphicsLayer {
        val covered = 1f - (motion?.progress ?: 1f)
        translationX = if (animate) -direction * size.width * covered * Underlap else 0f
    }.drawWithContent {
        drawContent()
        if (motion != null) drawRect(Color.Black, alpha = .10f * (1f - motion.progress))
    }) { content() }
}

@Composable
internal fun ActivityPage(
    taskId: Int, animateEntry: Boolean, closing: Boolean,
    back: () -> Unit, onClosed: () -> Unit, backEnabled: Boolean = true, content: @Composable () -> Unit
) {
    val scope = rememberCoroutineScope()
    val motion = remember { PageMotion(scope, opened = !animateEntry) }
    val entry = remember(taskId) { StackEntry(taskId, motion) }
    DisposableEffect(entry) {
        pages.add(entry)
        onDispose { pages.remove(entry) }
    }
    val windowRadius = LocalView.current.rootWindowInsets?.getRoundedCorner(android.view.RoundedCorner.POSITION_TOP_LEFT)?.radius
    val direction = if (LocalLayoutDirection.current == LayoutDirection.Ltr) 1f else -1f
    val animate = scope.coroutineContext[MotionDurationScale]?.scaleFactor != 0f
    LaunchedEffect(closing) {
        motion.settle(closing) { if (closing) onClosed() }
    }
    PredictiveBackHandler(enabled = backEnabled) { events ->
        try {
            events.collect { if (!closing) motion.follow(it.progress) }
            if (!closing) back()
        } catch (cancelled: CancellationException) {
            if (!closing && motion.interactive) motion.settle(false)
            throw cancelled
        }
    }
    Box(Modifier.fillMaxSize().clipToBounds()
        .then(if (!closing && backEnabled) Modifier.backSwipe(motion, direction, back) else Modifier)) {
        Box(Modifier.fillMaxSize().graphicsLayer {
            translationX = if (animate) direction * size.width * motion.progress else 0f
            alpha = if (animate) 1f else 1f - motion.progress
            val edge = if (animate) (motion.progress * 9f).coerceIn(0f, 1f) else 0f
            if (edge > 0f) {
                shape = RoundedRectangle((windowRadius?.toDp() ?: 24.dp) * edge)
                clip = true
                shadowElevation = 12.dp.toPx() * edge
            } else {
                clip = false
                shadowElevation = 0f
            }
        }.background(canvasColor())) {
            Underlay(taskId, entry, content)
        }
        if (closing) Box(Modifier.matchParentSize().blockTouches())
    }
}
