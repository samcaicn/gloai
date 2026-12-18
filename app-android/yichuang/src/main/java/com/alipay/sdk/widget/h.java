package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.app.k;
import glide.c_.b.a.b;
import glide.c_.b.j.n;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class h extends g {
    public b b;
    public WebView c;

    public h(Activity activity) {
        super(activity);
        WebView webView = new WebView(activity);
        this.c = webView;
        m(webView, activity);
        addView(this.c);
        WebViewClient bVar = new b(activity);
        this.b = bVar;
        this.c.setWebViewClient(bVar);
    }

    @Override // com.alipay.sdk.widget.g
    public void i() {
        this.b.a();
        removeAllViews();
    }

    @Override // com.alipay.sdk.widget.g
    public void j(String str) {
        this.c.loadUrl(str);
    }

    @Override // com.alipay.sdk.widget.g
    public boolean l() {
        if (this.c.canGoBack()) {
            if (!this.b.d()) {
                return true;
            }
            k b = k.b(k.NETWORK_ERROR.a());
            glide.c_.b.a.j.c(glide.c_.b.a.j.b(b.a(), b.b(), ""));
            this.a.finish();
            return true;
        }
        glide.c_.b.a.j.c(glide.c_.b.a.j.f());
        this.a.finish();
        return true;
    }

    public final void m(WebView webView, Context context) {
        WebSettings settings = this.c.getSettings();
        settings.setUserAgentString(settings.getUserAgentString() + n.u(context));
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMinimumFontSize(settings.getMinimumFontSize() + 8);
        settings.setAllowFileAccess(false);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(1);
        this.c.resumeTimers();
        this.c.setVerticalScrollbarOverlay(true);
        this.c.setDownloadListener(new glide.c_.b.k.g(this));
        try {
            try {
                this.c.removeJavascriptInterface("searchBoxJavaBridge_");
                this.c.removeJavascriptInterface("accessibility");
                this.c.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
                Method method = this.c.getClass().getMethod("removeJavascriptInterface", new Class[0]);
                if (method != null) {
                    method.invoke(this.c, "searchBoxJavaBridge_");
                    method.invoke(this.c, "accessibility");
                    method.invoke(this.c, "accessibilityTraversal");
                }
            }
        } catch (Throwable unused2) {
        }
    }
}
