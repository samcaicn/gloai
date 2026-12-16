package com.android.webview.chromium;

import android.webkit.ValueCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class r implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ValueCallback c;
    public final /* synthetic */ WebViewChromium d;

    public r(WebViewChromium webViewChromium, String str, boolean z, ValueCallback valueCallback) {
        this.a = str;
        this.b = z;
        this.c = valueCallback;
        this.d = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.saveWebArchive(this.a, this.b, this.c);
    }
}
