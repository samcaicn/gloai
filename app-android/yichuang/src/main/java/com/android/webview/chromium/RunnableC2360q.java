package com.android.webview.chromium;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.q, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC2360q implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ WebViewChromium f;

    public RunnableC2360q(WebViewChromium webViewChromium, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = WebViewChromium.l;
        this.f.d(this.a, this.b, this.c, this.d, this.e);
    }
}
