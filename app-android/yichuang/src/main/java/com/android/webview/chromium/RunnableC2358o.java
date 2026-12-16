package com.android.webview.chromium;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: com.android.webview.chromium.o, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC2358o implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ WebViewChromium c;

    public /* synthetic */ RunnableC2358o(WebViewChromium webViewChromium, String str, int i) {
        this.a = i;
        this.b = str;
        this.c = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.b;
        WebViewChromium webViewChromium = this.c;
        switch (this.a) {
            case 0:
                boolean z = WebViewChromium.l;
                webViewChromium.e(str);
                return;
            case 1:
                webViewChromium.findAllAsync(str);
                return;
            default:
                webViewChromium.removeJavascriptInterface(str);
                return;
        }
    }
}
