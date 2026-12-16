package org.chromium.android_webview;

import org.chromium.components.embedder_support.util.WebResourceResponseInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwWebResourceInterceptResponse {
    public final WebResourceResponseInfo a;
    public final boolean b;

    public AwWebResourceInterceptResponse(WebResourceResponseInfo webResourceResponseInfo, boolean z) {
        this.a = webResourceResponseInfo;
        this.b = z;
    }

    public final boolean getRaisedException() {
        return this.b;
    }

    public final WebResourceResponseInfo getResponse() {
        return this.a;
    }
}
