package org.chromium.android_webview;

import WV.AbstractC2262yi;
import WV.C1299je;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwDarkMode {
    public static boolean c;
    public C1299je a;
    public long b;

    public final boolean isAppUsingDarkTheme() {
        if (1 == AbstractC2262yi.a(this.a)) {
            return true;
        }
        return false;
    }

    public final void onNativeObjectDestroyed() {
        this.b = 0L;
    }
}
