package com.monika.gymchart

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Shows the Daily Gym Chart page that is packed inside the app (assets/index.html).
 * The page keeps its data in the WebView's local storage, so it stays on this phone.
 */
class MainActivity : ComponentActivity() {

    private lateinit var web: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Draw behind the system bars, then pad the page so nothing hides under them.
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val dark = Color.parseColor("#18181B")
        val root = FrameLayout(this)
        root.setBackgroundColor(dark)

        web = WebView(this)
        web.setBackgroundColor(dark)
        web.overScrollMode = WebView.OVER_SCROLL_NEVER
        root.addView(
            web,
            FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )
        setContentView(root)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val keyboard = insets.getInsets(WindowInsetsCompat.Type.ime())
            view.setPadding(bars.left, bars.top, bars.right, maxOf(bars.bottom, keyboard.bottom))
            WindowInsetsCompat.CONSUMED
        }
        val barStyle = WindowCompat.getInsetsController(window, root)
        barStyle.isAppearanceLightStatusBars = false
        barStyle.isAppearanceLightNavigationBars = false

        val settings = web.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true   // needed so the page can save its data
        settings.mediaPlaybackRequiresUserGesture = false
        settings.textZoom = 100
        settings.setSupportZoom(false)

        web.webViewClient = WebViewClient()
        web.webChromeClient = WebChromeClient()

        if (savedInstanceState == null) {
            web.loadUrl("file:///android_asset/index.html")
        } else {
            web.restoreState(savedInstanceState)
        }

        // Back button: the page handles it first (leave a section, previous card). If it
        // has nothing to go back to, the app closes as usual.
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                web.evaluateJavascript("window.gymBack ? window.gymBack() : false") { handled ->
                    if (handled != "true") {
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                        isEnabled = true
                    }
                }
            }
        })
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        web.saveState(outState)
    }
}
