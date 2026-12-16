package com.android.webview.chromium;

import android.content.Intent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class B implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Intent c;
    public final /* synthetic */ WebViewChromium d;

    public B(WebViewChromium webViewChromium, int i, int i2, Intent intent) {
        this.a = i;
        this.b = i2;
        this.c = intent;
        this.d = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.onActivityResult(this.a, this.b, this.c);
    }
}
