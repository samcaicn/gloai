package com.android.webview.chromium;

import java.util.concurrent.Callable;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class T implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ WebViewDatabaseAdapter c;

    public T(WebViewDatabaseAdapter webViewDatabaseAdapter, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = webViewDatabaseAdapter;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        TraceEvent i = TraceEvent.i("WebView.ApiCall.WEBVIEW_DATABASE_GET_HTTP_AUTH_USERNAME_PASSWORD", null);
        try {
            WebViewChromium.recordWebViewApiCall(78);
            String[] a = this.c.b.a(this.a, this.b);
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
}
