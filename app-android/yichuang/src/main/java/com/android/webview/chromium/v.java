package com.android.webview.chromium;

import android.os.Message;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class v implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Message b;
    public final /* synthetic */ WebViewChromium c;

    public /* synthetic */ v(WebViewChromium webViewChromium, Message message, int i) {
        this.a = i;
        this.b = message;
        this.c = webViewChromium;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.c.requestFocusNodeHref(this.b);
                return;
            case 1:
                this.c.requestImageRef(this.b);
                return;
            default:
                this.c.documentHasImages(this.b);
                return;
        }
    }
}
