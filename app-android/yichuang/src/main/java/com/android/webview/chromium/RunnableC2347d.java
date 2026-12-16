package com.android.webview.chromium;

import WV.AbstractC1489mc;
import android.webkit.ValueCallback;
import org.chromium.android_webview.AwQuotaManagerBridge;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.d, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2347d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2350g b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ValueCallback d;

    public /* synthetic */ RunnableC2347d(C2350g c2350g, String str, ValueCallback valueCallback, int i) {
        this.a = i;
        this.b = c2350g;
        this.c = str;
        this.d = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TraceEvent i;
        switch (this.a) {
            case 0:
                String str = this.c;
                ValueCallback valueCallback = this.d;
                C2350g c2350g = this.b;
                i = TraceEvent.i("WebView.APICall.Framework.WEB_STORAGE_GET_QUOTA_FOR_ORIGIN", null);
                try {
                    WebViewChromium.recordWebViewApiCall(103);
                    AwQuotaManagerBridge awQuotaManagerBridge = c2350g.b;
                    J.N.VJOOOZ(0, awQuotaManagerBridge.a, awQuotaManagerBridge, str, AbstractC1489mc.a(valueCallback), true);
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                } finally {
                }
            default:
                String str2 = this.c;
                ValueCallback valueCallback2 = this.d;
                C2350g c2350g2 = this.b;
                i = TraceEvent.i("WebView.APICall.Framework.WEB_STORAGE_GET_USAGE_FOR_ORIGIN", null);
                try {
                    WebViewChromium.recordWebViewApiCall(104);
                    AwQuotaManagerBridge awQuotaManagerBridge2 = c2350g2.b;
                    J.N.VJOOOZ(0, awQuotaManagerBridge2.a, awQuotaManagerBridge2, str2, AbstractC1489mc.a(valueCallback2), false);
                    if (i != null) {
                        i.close();
                        return;
                    }
                    return;
                } finally {
                }
        }
    }
}
