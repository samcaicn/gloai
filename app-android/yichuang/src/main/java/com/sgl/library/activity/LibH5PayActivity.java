package com.sgl.library.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.sgl.library.R;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LibH5PayActivity extends LibBaseActivity {
    public WebView b;
    public Map<String, String> e;
    public boolean c = false;
    public boolean d = false;

    /* renamed from: f, reason: collision with root package name */
    public String f303f = "PAYSDK_H5PayActivity";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends WebViewClient {
        public b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            webView.getSettings().setJavaScriptEnabled(true);
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            webView.getSettings().setJavaScriptEnabled(true);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            glide.v_.a.h.b.a(LibH5PayActivity.this.f303f, "url::" + str);
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!str.toUpperCase().contains("weixin://wap/pay".toUpperCase()) && !str.toUpperCase().contains("mqqapi://forward/url".toUpperCase()) && !str.toUpperCase().contains("alipays://platformapi/startApp".toUpperCase()) && !str.startsWith("weixin")) {
                if (str.contains("resulturl=close")) {
                    LibH5PayActivity.this.finish();
                }
                if (webView.getUrl() != null) {
                    LibH5PayActivity.this.e.put("Referer", webView.getUrl());
                }
                return false;
            }
            if (!LibH5PayActivity.this.c) {
                return false;
            }
            LibH5PayActivity.this.j();
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            LibH5PayActivity.this.startActivity(intent);
            LibH5PayActivity.this.c = false;
            LibH5PayActivity.this.d = true;
            return true;
        }
    }

    @Override // com.sgl.library.activity.LibBaseActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_h5_libpay);
        u();
        t();
        v();
    }

    @Override // com.sgl.library.activity.LibBaseActivity
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.b;
        if (webView != null) {
            webView.clearCache(true);
            this.b.removeAllViews();
            this.b.setWebViewClient(null);
            this.b.setWebChromeClient(null);
            this.b.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
            this.b.clearHistory();
            ((ViewGroup) this.b.getParent()).removeView(this.b);
            this.b.destroy();
            this.b = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            setResult(glide.v_.a.e.a.f413f);
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.d) {
            setResult(glide.v_.a.e.a.e);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void t() {
        try {
            String stringExtra = getIntent().getStringExtra(glide.v_.a.e.a.c);
            glide.v_.a.h.b.a(this.f303f, "content_url::" + stringExtra);
            if (stringExtra != null) {
                WebSettings settings = this.b.getSettings();
                settings.setSavePassword(false);
                settings.setSaveFormData(false);
                settings.setJavaScriptEnabled(true);
                settings.setSupportZoom(false);
                settings.setBuiltInZoomControls(false);
                settings.setUseWideViewPort(true);
                settings.setLoadWithOverviewMode(true);
                settings.setDomStorageEnabled(true);
                settings.setCacheMode(-1);
                HashMap hashMap = new HashMap();
                this.e = hashMap;
                hashMap.put("Referer", stringExtra);
                String encode = URLEncoder.encode(stringExtra, "utf-8");
                String encode2 = URLEncoder.encode("http://kaolamobi.com", "utf-8");
                this.b.loadUrl("http://paysdk.paiming666.com/paysdk/666/api/getWeixinH5PayAddOrder?mwebUrl=" + encode + "&mwebUrlredirect=" + encode2);
                glide.v_.a.h.b.a(this.f303f, "微信: http://paysdk.paiming666.com/paysdk/666/api/getWeixinH5PayAddOrder?mwebUrl=" + encode + "&mwebUrlredirect=" + encode2);
                this.b.setWebViewClient(new b());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void u() {
        this.d = false;
        this.c = true;
        this.b = (WebView) findViewById(R.id.web_pay);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v() {
        m(getString(R.string.show_progress));
    }
}
