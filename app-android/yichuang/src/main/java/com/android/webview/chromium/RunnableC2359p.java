package com.android.webview.chromium;

import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.p, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC2359p implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ WebViewChromium d;

    public RunnableC2359p(WebViewChromium webViewChromium, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TraceEvent i = TraceEvent.i("WebView.APICall.Framework.LOAD_DATA", null);
        try {
            WebViewChromium.recordWebViewApiCall(44);
            this.d.f.q(this.a, this.b, this.c);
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
