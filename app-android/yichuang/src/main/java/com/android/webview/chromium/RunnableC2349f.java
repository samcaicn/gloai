package com.android.webview.chromium;

import WV.CZ;
import org.chromium.android_webview.AwQuotaManagerBridge;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.f, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2349f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2350g b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC2349f(C2350g c2350g, Object obj, int i) {
        this.a = i;
        this.b = c2350g;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                CZ cz = (CZ) this.c;
                C2350g c2350g = this.b;
                TraceEvent i = TraceEvent.i("WebView.APICall.Framework.WEB_STORAGE_GET_ORIGINS", null);
                try {
                    WebViewChromium.recordWebViewApiCall(102);
                    AwQuotaManagerBridge awQuotaManagerBridge = c2350g.b;
                    J.N.VJOO(4, awQuotaManagerBridge.a, awQuotaManagerBridge, cz);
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
            default:
                String str = (String) this.c;
                C2350g c2350g2 = this.b;
                TraceEvent i2 = TraceEvent.i("WebView.APICall.Framework.WEB_STORAGE_DELETE_ORIGIN", null);
                try {
                    WebViewChromium.recordWebViewApiCall(101);
                    J.N.VJO(14, c2350g2.b.a, str);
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
        }
    }
}
