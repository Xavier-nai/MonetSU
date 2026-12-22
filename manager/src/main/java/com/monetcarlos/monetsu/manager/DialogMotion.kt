package com.monetcarlos.monetsu.manager

import android.view.Window
import android.view.WindowManager
import androidx.activity.OnBackPressedCallback
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogWindowProvider

internal class DialogMotion : OnBackPressedCallback(true) {
    var closing by mutableStateOf(false)
        private set
    private var afterClose: (() -> Unit)? = null

    override fun handleOnBackPressed() = close()

    fun close() = closeThen {}

    fun closeThen(action: () -> Unit) {
        if (closing) return
        afterClose = action
        closing = true
    }

    private var replacement: (() -> Unit)? = null

    fun replaceWith(action: () -> Unit) {
        if (closing) return
        replacement = action
        closing = true
    }

    fun complete(onClosed: () -> Unit) {
        (replacement ?: onClosed).invoke()
        replacement = null
        val action = afterClose
        afterClose = null
        action?.invoke()
    }
}

internal fun Modifier.blockTouches() = pointerInput(Unit) {
    awaitPointerEventScope { while (true) awaitPointerEvent() }
}

@Composable
internal fun AnimatedGlassDialog(onDismiss: () -> Unit, content: @Composable (DialogMotion) -> Unit) {
    val motion = remember { DialogMotion() }
    Dialog(onDismissRequest = motion::close) {
        val window = (LocalView.current.parent as DialogWindowProvider).window
        DialogFrame(motion, onDismiss, window = window) { content(motion) }
    }
}

@Composable
internal fun DialogFrame(
    motion: DialogMotion, onClosed: () -> Unit, window: Window? = null,
    replacesDialog: Boolean = false, keepDim: Boolean = false,
    content: @Composable () -> Unit,
) {
    val state = remember(motion) { MutableTransitionState(false) }
    LaunchedEffect(motion.closing) { state.targetState = !motion.closing }
    LaunchedEffect(state.isIdle, state.currentState, motion.closing) {
        if (motion.closing && state.isIdle && !state.currentState) {
            motion.complete(onClosed)
        }
    }
    val dim by animateFloatAsState(
        if (state.targetState || (if (motion.closing) keepDim else replacesDialog)) .32f else 0f,
        tween(180), label = "Dialog backdrop"
    )
    if (window != null) {
        val radius = with(LocalDensity.current) { 20.dp.roundToPx() }
        DisposableEffect(window, radius) {
            window.setWindowAnimations(0)
            window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            onDispose { window.clearFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND) }
        }
        LaunchedEffect(window, radius) {
            snapshotFlow { dim }.collect { amount ->
                window.attributes = window.attributes.apply {
                    dimAmount = amount
                    blurBehindRadius = (radius * amount / .32f).toInt()
                }
            }
        }
    }
    Box(if (window == null) Modifier.fillMaxSize() else Modifier, contentAlignment = Alignment.Center) {
        if (window == null) {
            Box(Modifier.matchParentSize().drawBehind { drawRect(Color.Black, alpha = dim) }
                .clickable(remember { MutableInteractionSource() }, null, onClick = motion::close)
                .semantics { hideFromAccessibility() })
        }
        AnimatedVisibility(visibleState = state,
            enter = scaleIn(spring(.86f, 242f), .88f) + fadeIn(tween(140)),
            exit = scaleOut(tween(175), .95f) + fadeOut(tween(150))) {
            content()
        }
        if (motion.closing) Box(Modifier.matchParentSize().blockTouches())
    }
}
