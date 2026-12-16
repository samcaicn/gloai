package com.android.webview.chromium;

import WV.JZ;
import android.webkit.WebViewDelegate;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class M {
    public final /* synthetic */ WebViewChromium a;

    public M(WebViewChromium webViewChromium) {
        this.a = webViewChromium;
    }

    public final JZ a() {
        WebViewDelegate webViewDelegate = this.a.i.d;
        Objects.requireNonNull(webViewDelegate);
        return new JZ(webViewDelegate);
    }
}
