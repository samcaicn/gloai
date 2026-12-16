package org.chromium.components.crash.browser;

import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ChildProcessCrashObserver {
    public static void childCrashed(int i) {
        Log.w("cr_ChildCrashObserver", "Ignoring crash observed before a callback was registered...");
    }
}
