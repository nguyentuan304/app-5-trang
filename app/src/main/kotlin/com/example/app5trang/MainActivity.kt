package com.example.app5trang

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var topBar: LinearLayout
    private lateinit var btnBack: ImageButton
    private lateinit var btnReload: ImageButton
    private lateinit var bottomNav: BottomNavigationView

    private lateinit var webViews: List<WebView>
    private var currentIndex = 0

    private val urls = listOf(
        "https://example.com",
        "https://example.org",
        "https://example.net",
        "https://developer.android.com",
        "https://github.com"
    )

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        topBar = findViewById(R.id.topBar)
        btnBack = findViewById(R.id.btnBack)
        btnReload = findViewById(R.id.btnReload)
        bottomNav = findViewById(R.id.bottomNav)

        webViews = listOf(
            findViewById(R.id.webView1),
            findViewById(R.id.webView2),
            findViewById(R.id.webView3),
            findViewById(R.id.webView4),
            findViewById(R.id.webView5)
        )

        webViews.forEachIndexed { index, webView ->
            configureWebView(webView)
            webView.loadUrl(urls[index])
        }

        btnBack.setOnClickListener {
            val current = webViews[currentIndex]
            if (current.canGoBack()) {
                current.goBack()
            }
        }

        btnReload.setOnClickListener {
            webViews[currentIndex].reload()
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_1 -> switchTab(0)
                R.id.nav_2 -> switchTab(1)
                R.id.nav_3 -> switchTab(2)
                R.id.nav_4 -> switchTab(3)
                R.id.nav_5 -> switchTab(4)
                else -> false
            }
        }

        switchTab(0)

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val current = webViews[currentIndex]
                if (current.canGoBack()) {
                    current.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    @SuppressLint("SetJavaScriptEnabled")
    private fun configureWebView(webView: WebView) {
        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            cacheMode = WebSettings.LOAD_DEFAULT
        }
        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean = false
        }
    }

    private fun switchTab(index: Int): Boolean {
        if (index !in webViews.indices) return false
        currentIndex = index
        webViews.forEachIndexed { i, wv ->
            wv.visibility = if (i == index) View.VISIBLE else View.GONE
        }
        topBar.visibility = View.VISIBLE
        return true
    }
}
