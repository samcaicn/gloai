package com.android.webview.chromium;

import android.view.MotionEvent;
import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class I implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MotionEvent b;
    public final /* synthetic */ WebViewChromium c;

    public /* synthetic */ I(WebViewChromium webViewChromium, MotionEvent motionEvent, int i) {
        this.a = i;
        this.b = motionEvent;
        this.c = webViewChromium;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(this.c.onTouchEvent(this.b));
            case 1:
                return Boolean.valueOf(this.c.onHoverEvent(this.b));
            default:
                return Boolean.valueOf(this.c.onGenericMotionEvent(this.b));
        }
    }
}
