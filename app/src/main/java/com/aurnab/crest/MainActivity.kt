package com.aurnab.crest

import android.annotation.SuppressLint
import android.os.Bundle
import android.webkit.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var wv: WebView? = null

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val webView = WebView(this)
        wv = webView
        setContentView(webView)

        webView.settings.apply {
            javaScriptEnabled                = true
            domStorageEnabled                = true
            allowFileAccess                  = true
            allowContentAccess               = true
            mixedContentMode                 = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            allowUniversalAccessFromFileURLs = true
            allowFileAccessFromFileURLs      = true
            useWideViewPort                  = true
            loadWithOverviewMode             = true
        }

        webView.webChromeClient = WebChromeClient()
        webView.webViewClient   = WebViewClient()
        webView.loadUrl("file:///android_asset/app/index.html")
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (wv?.canGoBack() == true) wv?.goBack()
        else super.onBackPressed()
    }

    override fun onDestroy() {
        wv?.destroy()
        wv = null
        super.onDestroy()
    }
}
