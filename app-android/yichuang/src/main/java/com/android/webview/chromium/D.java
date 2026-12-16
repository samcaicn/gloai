package com.android.webview.chromium;

import android.view.KeyEvent;
import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class D implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ KeyEvent c;
    public final /* synthetic */ WebViewChromium d;

    public D(int i, int i2, KeyEvent keyEvent, WebViewChromium webViewChromium) {
        this.a = i;
        this.b = i2;
        this.c = keyEvent;
        this.d = webViewChromium;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Boolean.valueOf(this.d.onKeyMultiple(this.a, this.b, this.c));
    }
}
