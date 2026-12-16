package com.android.webview.chromium;

import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.u, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CallableC2363u implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ WebViewChromium c;

    public /* synthetic */ CallableC2363u(WebViewChromium webViewChromium, boolean z, int i) {
        this.a = i;
        this.b = z;
        this.c = webViewChromium;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(this.c.pageUp(this.b));
            default:
                return Boolean.valueOf(this.c.pageDown(this.b));
        }
    }
}
