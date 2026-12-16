package com.android.webview.chromium;

import android.os.Bundle;
import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.m, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CallableC2356m implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ WebViewChromium c;

    public /* synthetic */ CallableC2356m(WebViewChromium webViewChromium, Bundle bundle, int i) {
        this.a = i;
        this.b = bundle;
        this.c = webViewChromium;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return this.c.saveState(this.b);
            default:
                return this.c.restoreState(this.b);
        }
    }
}
