package com.monetcarlos.monetsu.manager

import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.platform.ComposeView
import com.monetcarlos.monetsu.manager.glass.GlassHdr
import com.monetcarlos.monetsu.manager.glass.LocalGlassHdr

abstract class SubpageActivity : LocalizedActivity() {
    private var closing by mutableStateOf(false)
    private val hdr by lazy { GlassHdr(this) }
    private var animateEntry = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        animateEntry = savedInstanceState == null
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(OVERRIDE_TRANSITION_OPEN, 0, 0)
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, 0, 0)
        }
        hdr.applyPreferences()
    }

    override fun onResume() {
        super.onResume()
        hdr.applyPreferences()
    }

    override fun onStop() {
        hdr.stop()
        super.onStop()
    }

    protected fun showSubpage(content: @Composable () -> Unit) {
        setContentView(ComposeView(this).apply { setContent {
            ActivityPage(taskId, animateEntry, closing, ::returnToParent, ::finish) {
                CompositionLocalProvider(LocalGlassHdr provides hdr, content = content)
            }
        } })
    }

    protected fun returnToParent() {
        closing = true
    }

    override fun finish() {
        super.finish()
        if (Build.VERSION.SDK_INT < 34) {
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
        }
    }
}
