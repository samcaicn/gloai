package com.android.webview.chromium;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class PrefetchNetworkException extends PrefetchException {
    public final int a;

    public PrefetchNetworkException(int i) {
        super("Server error");
        this.a = i;
    }
}
