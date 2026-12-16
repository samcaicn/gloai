package com.android.webview.chromium;

import WV.AbstractC0453Rm;
import android.app.compat.CompatChanges;
import android.os.Build;
import android.webkit.WebViewDelegate;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
class WebViewChromiumFactoryProviderForB extends WebViewChromiumFactoryProvider {
    public WebViewChromiumFactoryProviderForB(WebViewDelegate webViewDelegate) {
        super(webViewDelegate);
    }

    public static WebViewChromiumFactoryProvider create(WebViewDelegate webViewDelegate) {
        return new WebViewChromiumFactoryProviderForB(webViewDelegate);
    }

    @Override // com.android.webview.chromium.WebViewChromiumFactoryProvider
    public final boolean k() {
        if (Build.VERSION.SDK_INT >= 35) {
            if (!AbstractC0453Rm.a) {
                AbstractC0453Rm.a();
            }
            if (AbstractC0453Rm.c) {
                return CompatChanges.isChangeEnabled(364980165L);
            }
            return false;
        }
        return false;
    }

    @Override // com.android.webview.chromium.WebViewChromiumFactoryProvider
    public final boolean l() {
        if (Build.VERSION.SDK_INT >= 35) {
            if (!AbstractC0453Rm.a) {
                AbstractC0453Rm.a();
            }
            if (AbstractC0453Rm.d) {
                return CompatChanges.isChangeEnabled(371034303L);
            }
            return false;
        }
        return false;
    }

    @Override // com.android.webview.chromium.WebViewChromiumFactoryProvider
    public boolean shouldEnableChips() {
        if (Build.VERSION.SDK_INT >= 35) {
            if (!AbstractC0453Rm.a) {
                AbstractC0453Rm.a();
            }
            if (AbstractC0453Rm.b) {
                return CompatChanges.isChangeEnabled(380890146L);
            }
            return false;
        }
        return false;
    }
}
