package org.chromium.android_webview;

import WV.AbstractC2099w9;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JsReplyProxy extends AbstractC2099w9 {
    public long b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.chromium.android_webview.JsReplyProxy] */
    public static JsReplyProxy create(long j) {
        ?? obj = new Object();
        obj.b = j;
        return obj;
    }

    public final void onDestroy() {
        this.b = 0L;
    }
}
