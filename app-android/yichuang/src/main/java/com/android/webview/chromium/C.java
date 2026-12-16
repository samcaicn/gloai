package com.android.webview.chromium;

import android.os.Parcelable;
import android.view.DragEvent;
import android.view.KeyEvent;
import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebViewChromium b;
    public final /* synthetic */ Parcelable c;

    public /* synthetic */ C(WebViewChromium webViewChromium, Parcelable parcelable, int i) {
        this.a = i;
        this.c = parcelable;
        this.b = webViewChromium;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(this.b.onDragEvent((DragEvent) this.c));
            default:
                return Boolean.valueOf(this.b.dispatchKeyEvent((KeyEvent) this.c));
        }
    }
}
