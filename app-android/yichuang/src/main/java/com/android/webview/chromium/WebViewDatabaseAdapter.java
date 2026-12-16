package com.android.webview.chromium;

import WV.C0589Ws;
import android.webkit.WebViewDatabase;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class WebViewDatabaseAdapter extends WebViewDatabase {
    public final WebViewChromiumFactoryProvider a;
    public final C0589Ws b;

    public WebViewDatabaseAdapter(WebViewChromiumFactoryProvider webViewChromiumFactoryProvider, C0589Ws c0589Ws, AwBrowserContext awBrowserContext) {
        this.a = webViewChromiumFactoryProvider;
        this.b = c0589Ws;
    }

    @Override // android.webkit.WebViewDatabase
    public void clearHttpAuthUsernamePassword() {
        if (!ThreadUtils.f()) {
            this.a.a(new Q(this));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.ApiCall.WEBVIEW_DATABASE_CLEAR_HTTP_AUTH_USERNAME_PASSWORD", null);
        try {
            WebViewChromium.recordWebViewApiCall(80);
            C0589Ws c0589Ws = this.b;
            if (c0589Ws.e()) {
                c0589Ws.a.delete("httpauth", null, null);
            }
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.webkit.WebViewDatabase
    public void clearUsernamePassword() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.WEBVIEW_DATABASE_CLEAR_USERNAME_PASSWORD", null);
        try {
            WebViewChromium.recordWebViewApiCall(81);
            if (i != null) {
                i.close();
            }
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.webkit.WebViewDatabase
    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        if (!ThreadUtils.f()) {
            return (String[]) this.a.g(new T(this, str, str2));
        }
        TraceEvent i = TraceEvent.i("WebView.ApiCall.WEBVIEW_DATABASE_GET_HTTP_AUTH_USERNAME_PASSWORD", null);
        try {
            WebViewChromium.recordWebViewApiCall(78);
            String[] a = this.b.a(str, str2);
            if (i != null) {
                i.close();
            }
            return a;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.webkit.WebViewDatabase
    public boolean hasFormData() {
        return false;
    }

    @Override // android.webkit.WebViewDatabase
    public boolean hasHttpAuthUsernamePassword() {
        if (!ThreadUtils.f()) {
            return ((Boolean) this.a.g(new P(this))).booleanValue();
        }
        TraceEvent i = TraceEvent.i("WebView.ApiCall.WEBVIEW_DATABASE_HAS_HTTP_AUTH_USERNAME_PASSWORD", null);
        try {
            WebViewChromium.recordWebViewApiCall(83);
            boolean b = this.b.b();
            if (i != null) {
                i.close();
            }
            return b;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.webkit.WebViewDatabase
    public boolean hasUsernamePassword() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.WEBVIEW_DATABASE_HAS_USERNAME_PASSWORD", null);
        try {
            WebViewChromium.recordWebViewApiCall(84);
            if (i != null) {
                i.close();
            }
            return false;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    @Override // android.webkit.WebViewDatabase
    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!ThreadUtils.f()) {
            this.a.a(new S(this, str, str2, str3, str4));
            return;
        }
        TraceEvent i = TraceEvent.i("WebView.ApiCall.WEBVIEW_DATABASE_SET_HTTP_AUTH_USERNAME_PASSWORD", null);
        try {
            WebViewChromium.recordWebViewApiCall(85);
            this.b.d(str, str2, str3, str4);
            if (i != null) {
                i.close();
            }
        } finally {
        }
    }

    @Override // android.webkit.WebViewDatabase
    public void clearFormData() {
    }
}
