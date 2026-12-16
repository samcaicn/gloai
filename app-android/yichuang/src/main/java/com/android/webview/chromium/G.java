package com.android.webview.chromium;

import android.graphics.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class G implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ WebViewChromium d;

    public G(WebViewChromium webViewChromium, boolean z, int i, Rect rect) {
        this.a = z;
        this.b = i;
        this.c = rect;
        this.d = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.onFocusChanged(this.a, this.b, this.c);
    }
}
