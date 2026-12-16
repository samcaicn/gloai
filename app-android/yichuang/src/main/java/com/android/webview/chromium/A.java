package com.android.webview.chromium;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class A implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ WebViewChromium e;

    public A(WebViewChromium webViewChromium, int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
        this.e = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.onOverScrolled(this.a, this.b, this.c, this.d);
    }
}
