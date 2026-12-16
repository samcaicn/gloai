package com.android.webview.chromium;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class z implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WebViewChromium c;
    public final /* synthetic */ Parcelable d;

    public /* synthetic */ z(WebViewChromium webViewChromium, int i, Parcelable parcelable, int i2) {
        this.a = i2;
        this.b = i;
        this.d = parcelable;
        this.c = webViewChromium;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(this.c.performAccessibilityAction(this.b, (Bundle) this.d));
            default:
                return Boolean.valueOf(this.c.requestFocus(this.b, (Rect) this.d));
        }
    }
}
