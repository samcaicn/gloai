package com.bytedance.android.openbroadcast.plugin.auth;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.bytedance.android.live.m.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import me.ele.lancet.base.a;
import me.ele.lancet.base.annotations.Insert;
import me.ele.lancet.base.annotations.TargetClass;
import me.ele.lancet.base.c;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class AuthWebViewCache {
    private static ArrayList<WeakReference<WebView>> webViewCache = new ArrayList<>(2);

    public static synchronized WebView require() {
        synchronized (AuthWebViewCache.class) {
            for (int size = webViewCache.size() - 1; size >= 0; size--) {
                WebView webView = webViewCache.remove(size).get();
                if (webView != null) {
                    return webView;
                }
            }
            return new SSWebView(b.a());
        }
    }

    public static synchronized void release(WebView webView) {
        synchronized (AuthWebViewCache.class) {
            if (webView == null) {
                return;
            }
            releaseWebView(webView);
            for (int size = webViewCache.size() - 1; size >= 0; size--) {
                if (webViewCache.get(size).get() == null) {
                    webViewCache.set(size, new WeakReference<>(webView));
                    return;
                }
            }
            webViewCache.add(new WeakReference<>(webView));
        }
    }

    public static void releaseWebView(WebView webView) {
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(webView);
        }
        webView.removeAllViews();
        webView.stopLoading();
        webView.setWebViewClient(null);
        webView.setWebChromeClient(null);
        webView.loadUrl("about:blank");
        webView.clearHistory();
    }

    public static synchronized void clearCache() {
        synchronized (AuthWebViewCache.class) {
            Iterator<WeakReference<WebView>> it = webViewCache.iterator();
            while (it.hasNext()) {
                final WebView webView = it.next().get();
                if (webView != null) {
                    Objects.requireNonNull(webView);
                    webView.post(new Runnable() { // from class: com.bytedance.android.openbroadcast.plugin.auth.-$$Lambda$yyRl_CxB7wekM5Upz5HSNI-cmno
                        @Override // java.lang.Runnable
                        public final void run() {
                            webView.destroy();
                        }
                    });
                }
            }
            webViewCache.clear();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SSWebView extends WebView {
        private int progress;

        public SSWebView(Context context) {
            super(context);
            this.progress = -1;
        }

        @Override // android.webkit.WebView
        public int getProgress() {
            int i = this.progress;
            return i >= 0 ? i : super.getProgress();
        }

        public void setProgress(int i) {
            this.progress = i;
        }
    }

    @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity")
    @Insert("initWebView")
    public void hookInitWebView(Context context) {
        WebView require = require();
        require.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        WebSettings settings = require.getSettings();
        if (settings != null) {
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setJavaScriptEnabled(true);
            settings.setSaveFormData(false);
            settings.setSavePassword(false);
            settings.setAllowFileAccess(false);
        }
        c.a(require, "mContentWebView");
    }

    @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity")
    @Insert("onDestroy")
    public void hookWebViewDestroy() {
        Object a = c.a("mContentWebView");
        if (a instanceof WebView) {
            release((WebView) a);
            c.a((Object) null, "mContentWebView");
        }
        a.a();
    }

    @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$AuthWebViewClient")
    @Insert("onPageStarted")
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (webView instanceof SSWebView) {
            ((SSWebView) webView).setProgress(-1);
        }
        a.a();
    }

    @TargetClass(scope = me.ele.lancet.base.b.SELF, value = "com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$AuthWebViewClient")
    @Insert("onPageFinished")
    public void onPageFinished(WebView webView, String str) {
        if (webView instanceof SSWebView) {
            ((SSWebView) webView).setProgress(100);
        }
        a.a();
    }
}
