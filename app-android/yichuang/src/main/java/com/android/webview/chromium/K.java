package com.android.webview.chromium;

import android.graphics.Rect;
import android.view.View;
import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class K implements Callable {
    public final /* synthetic */ View a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ WebViewChromium d;

    public K(WebViewChromium webViewChromium, View view, Rect rect, boolean z) {
        this.a = view;
        this.b = rect;
        this.c = z;
        this.d = webViewChromium;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Boolean.valueOf(this.d.requestChildRectangleOnScreen(this.a, this.b, this.c));
    }
}
