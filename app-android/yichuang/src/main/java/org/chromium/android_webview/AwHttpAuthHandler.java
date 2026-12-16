package org.chromium.android_webview;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwHttpAuthHandler {
    public long a;
    public final boolean b;

    public AwHttpAuthHandler(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public static AwHttpAuthHandler create(long j, boolean z) {
        return new AwHttpAuthHandler(j, z);
    }

    public final void handlerDestroyed() {
        this.a = 0L;
    }
}
