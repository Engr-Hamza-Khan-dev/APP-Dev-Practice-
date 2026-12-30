package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WebViewActivity extends AppCompatActivity {

    private static final String DEFAULT_URL = "https://www.hamza-khan.tech";

    private WebView webView;
    private EditText etUrl;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_webview);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        webView = findViewById(R.id.webView);
        etUrl = findViewById(R.id.etUrl);
        progressBar = findViewById(R.id.webProgressBar);
        Button btnBack = findViewById(R.id.btnWebBack);
        Button btnForward = findViewById(R.id.btnWebForward);
        Button btnRefresh = findViewById(R.id.btnWebRefresh);
        Button btnGo = findViewById(R.id.btnGoUrl);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (etUrl != null && url != null) {
                    etUrl.setText(url);
                }
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (progressBar != null) {
                    progressBar.setProgress(newProgress);
                    progressBar.setVisibility(newProgress < 100 ? View.VISIBLE : View.GONE);
                }
            }
        });

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                if (webView.canGoBack()) {
                    webView.goBack();
                }
            });
        }

        if (btnForward != null) {
            btnForward.setOnClickListener(v -> {
                if (webView.canGoForward()) {
                    webView.goForward();
                }
            });
        }

        if (btnRefresh != null) {
            btnRefresh.setOnClickListener(v -> webView.reload());
        }

        if (btnGo != null) {
            btnGo.setOnClickListener(v -> loadEnteredUrl());
        }

        if (etUrl != null) {
            etUrl.setOnEditorActionListener((v, actionId, event) -> {
                if (actionId == EditorInfo.IME_ACTION_GO) {
                    loadEnteredUrl();
                    return true;
                }
                return false;
            });
        }

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView != null && webView.canGoBack()) {
                    webView.goBack();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        webView.loadUrl(DEFAULT_URL);
    }

    private void loadEnteredUrl() {
        if (etUrl == null || webView == null) {
            return;
        }
        String rawUrl = etUrl.getText().toString().trim();
        if (rawUrl.isEmpty()) {
            return;
        }
        if (!rawUrl.startsWith("http://") && !rawUrl.startsWith("https://")) {
            rawUrl = "https://" + rawUrl;
        }
        webView.loadUrl(rawUrl);
    }
}