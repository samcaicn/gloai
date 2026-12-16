package org.chromium.android_webview.safe_browsing;

import WV.InterfaceC1218iM;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AwSafeBrowsingSafeModeAction implements InterfaceC1218iM {
    public static boolean a;

    public static boolean isSafeBrowsingDisabled() {
        return a;
    }

    @Override // WV.InterfaceC1218iM
    public final String a() {
        return "disable_safe_browsing";
    }

    @Override // WV.InterfaceC1218iM
    public final boolean b() {
        a = true;
        return true;
    }
}
