package com.example.app5trang

import android.os.Bundle
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var webViews: List<WebView>
    private lateinit var topBar: LinearLayout
    private var currentIndex = 0

    private val urls = listOf(
        "https://example.com",
        "https://example.org",
        "https://example.net",
        "https://developer.android.com",
        "https://github.com"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        topBar = findViewById(R.id.topBar)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val btnReload = findViewById<ImageButton>(R.id.btnReload)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        webViews = listOf(
            findViewById(R.id.webView1),
            findViewById(R.id.webView2),
            findViewById(R.id.webView3),
            findViewById(R.id.webView4),
            findViewById(R.id.webView5)
        )

        webViews.forEachIndexed { index, webView ->
            setupWebView(webView)
            webView.loadUrl(urls[index])
        }

        val titles = listOf("Trang 1", "Trang 2", "Trang 3", "Trang 4", "Trang 5")
        titles.forEachIndexed { index, title ->
            bottomNav.menu.add(0, index, index, title)
        }

        bottomNav.setOnItemSelectedListener { item ->
            switchTab(item.itemId)
            true
        }

        btnBack.setOnClickListener {
            val active = webViews[currentIndex]
            if (active.canGoBack()) active.goBack()
        }

        btnReload.setOnClickListener {
            webViews[currentIndex].reload()
        }

        switchTab(0)
    }

    private fun setupWebView(webView: WebView) {
        webView.settings.apply {
            javaScriptEnabled = true
