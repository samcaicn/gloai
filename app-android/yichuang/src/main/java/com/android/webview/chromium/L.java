package com.android.webview.chromium;

import WV.Y6;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class L implements Y6 {
    public final /* synthetic */ WebViewChromium a;

    public L(WebViewChromium webViewChromium) {
        this.a = webViewChromium;
    }

    @Override // WV.Y6
    public final int a() {
        return this.a.b.super_getScrollBarStyle();
    }

    @Override // WV.DY
    public final boolean b(KeyEvent keyEvent) {
        return this.a.b.super_dispatchKeyEvent(keyEvent);
    }

    @Override // WV.Y6
    public final void c(int i, int i2) {
        this.a.b.setMeasuredDimension(i, i2);
    }

    @Override // WV.DY
    public final boolean d(MotionEvent motionEvent) {
        return this.a.b.super_onGenericMotionEvent(motionEvent);
    }

    @Override // WV.Y6
    public final void e(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.a.b.overScrollBy(i, i2, i3, i4, i5, i6, 0, 0, z);
    }

    @Override // WV.Y6
    public final void f(Intent intent) {
        this.a.b.super_startActivityForResult(intent, 100);
    }

    @Override // WV.DY
    public final boolean g(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // WV.Y6
    public final void h(int i, int i2) {
        this.a.b.super_scrollTo(i, i2);
    }

    @Override // WV.DY
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
    }
}
