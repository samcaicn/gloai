package com.android.webview.chromium;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewStructure;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class y implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WebViewChromium c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y(WebViewChromium webViewChromium, Object obj, int i, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = i;
        this.c = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.c.onProvideAutofillVirtualStructure((ViewStructure) this.d, this.b);
                return;
            case 1:
                this.c.onVisibilityChanged((View) this.d, this.b);
                return;
            default:
                this.c.setLayerType(this.b, (Paint) this.d);
                return;
        }
    }

    public y(WebViewChromium webViewChromium, int i, Paint paint) {
        this.a = 2;
        this.b = i;
        this.d = paint;
        this.c = webViewChromium;
    }
}
