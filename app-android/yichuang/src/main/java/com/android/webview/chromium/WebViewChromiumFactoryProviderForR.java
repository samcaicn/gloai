package com.android.webview.chromium;

import android.webkit.WebViewDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
class WebViewChromiumFactoryProviderForR extends WebViewChromiumFactoryProvider {
    public WebViewChromiumFactoryProviderForR(WebViewDelegate webViewDelegate) {
        super(webViewDelegate);
    }

    public static WebViewChromiumFactoryProvider create(WebViewDelegate webViewDelegate) {
        return new WebViewChromiumFactoryProviderForR(webViewDelegate);
    }
}
