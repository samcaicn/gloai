package com.android.webview.chromium;

import WV.AbstractC1489mc;
import WV.AbstractC2163x9;
import WV.C0944e8;
import WV.C1425lc;
import WV.RunnableC1361kc;
import WV.RunnableC2143wr;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import com.android.webview.chromium.C2345b;
import java.util.Objects;
import org.chromium.base.ThreadUtils;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.b, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2345b extends GeolocationPermissions {
    public final WebViewChromiumFactoryProvider a;
    public final C0944e8 b;

    public C2345b(WebViewChromiumFactoryProvider webViewChromiumFactoryProvider, C0944e8 c0944e8) {
        this.a = webViewChromiumFactoryProvider;
        this.b = c0944e8;
    }

    @Override // android.webkit.GeolocationPermissions
    public final void allow(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GEOLOCATION_PERMISSIONS_ALLOW", null);
        try {
            WebViewChromium.recordWebViewApiCall(230);
            if (!ThreadUtils.f()) {
                this.a.a(new RunnableC2143wr(this, str, 0));
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            this.b.a(str);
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

    @Override // android.webkit.GeolocationPermissions
    public final void clear(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GEOLOCATION_PERMISSIONS_CLEAR", null);
        try {
            WebViewChromium.recordWebViewApiCall(231);
            if (!ThreadUtils.f()) {
                this.a.a(new RunnableC2143wr(this, str, 1));
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            C0944e8 c0944e8 = this.b;
            c0944e8.getClass();
            String c = C0944e8.c(str);
            if (c != null) {
                c0944e8.a.edit().remove(c).apply();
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

    @Override // android.webkit.GeolocationPermissions
    public final void clearAll() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GEOLOCATION_PERMISSIONS_CLEAR_ALL", null);
        try {
            WebViewChromium.recordWebViewApiCall(232);
            boolean f = ThreadUtils.f();
            final C0944e8 c0944e8 = this.b;
            if (!f) {
                WebViewChromiumFactoryProvider webViewChromiumFactoryProvider = this.a;
                Objects.requireNonNull(c0944e8);
                webViewChromiumFactoryProvider.a(new Runnable() { // from class: WV.yr
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0944e8.this.b();
                    }
                });
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            c0944e8.b();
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

    @Override // android.webkit.GeolocationPermissions
    public final void getAllowed(final String str, final ValueCallback valueCallback) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GEOLOCATION_PERMISSIONS_GET_ALLOWED", null);
        try {
            WebViewChromium.recordWebViewApiCall(233);
            if (!ThreadUtils.f()) {
                this.a.a(new Runnable() { // from class: WV.xr
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1425lc a = AbstractC1489mc.a(valueCallback);
                        C0944e8 c0944e8 = C2345b.this.b;
                        c0944e8.getClass();
                        String c = C0944e8.c(str);
                        boolean z = false;
                        if (c != null && c0944e8.a.getBoolean(c, false)) {
                            z = true;
                        }
                        Boolean valueOf = Boolean.valueOf(z);
                        a.getClass();
                        AbstractC2163x9.b(new RunnableC1361kc(a, valueOf));
                    }
                });
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            C0944e8 c0944e8 = this.b;
            C1425lc a = AbstractC1489mc.a(valueCallback);
            c0944e8.getClass();
            String c = C0944e8.c(str);
            boolean z = false;
            if (c != null && c0944e8.a.getBoolean(c, false)) {
                z = true;
            }
            Boolean valueOf = Boolean.valueOf(z);
            a.getClass();
            AbstractC2163x9.b(new RunnableC1361kc(a, valueOf));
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

    @Override // android.webkit.GeolocationPermissions
    public final void getOrigins(ValueCallback valueCallback) {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.GEOLOCATION_PERMISSIONS_GET_ORIGINS", null);
        try {
            WebViewChromium.recordWebViewApiCall(234);
            if (!ThreadUtils.f()) {
                this.a.a(new RunnableC2143wr(this, valueCallback, 2));
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            this.b.d(AbstractC1489mc.a(valueCallback));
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
}
