package com.wevlo.studio;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView wevloWebView;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wevloWebView = findViewById(R.id.wevloWebView);
        WebSettings settings = wevloWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);

        wevloWebView.setWebViewClient(new WebViewClient());
        wevloWebView.setWebChromeClient(new WebChromeClient());
        wevloWebView.loadUrl("file:///android_asset/index.html");
    }

    @Override
    public void onBackPressed() {
        if (wevloWebView != null && wevloWebView.canGoBack()) {
            wevloWebView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
