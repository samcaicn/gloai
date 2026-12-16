package org.chromium.components.crash.browser;

import J.N;
import WV.AbstractC1337kE;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CrashpadMain {
    public static void a() {
        try {
            System.loadLibrary(AbstractC1337kE.a[0]);
        } catch (UnsatisfiedLinkError e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] strArr) {
        a();
        N.VO(8, strArr);
    }
}
