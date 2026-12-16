package com.android.webview.chromium;

import WV.AbstractC1489mc;
import android.webkit.ValueCallback;
import java.util.Map;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.n, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC2357n implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ WebViewChromium c;
    public final /* synthetic */ Object d;

    public /* synthetic */ RunnableC2357n(WebViewChromium webViewChromium, String str, Object obj, int i) {
        this.a = i;
        this.b = str;
        this.d = obj;
        this.c = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebViewChromium webViewChromium = this.c;
        String str = this.b;
        Object obj = this.d;
        switch (this.a) {
            case 0:
                boolean z = WebViewChromium.l;
                webViewChromium.f(str, (Map) obj);
                return;
            case 1:
                TraceEvent i = TraceEvent.i("WebView.APICall.Framework.POST_URL", null);
                try {
                    WebViewChromium.recordWebViewApiCall(56);
                    webViewChromium.f.A(str, (byte[]) obj);
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (i != null) {
                        try {
                            i.close();
                        } catch (Throwable unused) {
                        }
                    }
                    throw th;
                }
            case 2:
                TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.EVALUATE_JAVASCRIPT", null);
                try {
                    WebViewChromium.recordWebViewApiCall(19);
                    webViewChromium.f.l(str, AbstractC1489mc.a((ValueCallback) obj));
                    if (i2 != null) {
                        i2.close();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (i2 != null) {
                        try {
                            i2.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    throw th2;
                }
            default:
                webViewChromium.addJavascriptInterface(obj, str);
                return;
        }
    }

    public RunnableC2357n(WebViewChromium webViewChromium, Object obj, String str) {
        this.a = 3;
        this.d = obj;
        this.b = str;
        this.c = webViewChromium;
    }
}
