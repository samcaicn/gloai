package org.chromium.base;

import WV.C1403lG;
import WV.I3;
import WV.K3;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ApplicationStatus {
    public static final Map a = Collections.synchronizedMap(new HashMap());
    public static I3 b;
    public static C1403lG c;

    static {
        Collections.synchronizedMap(new HashMap());
    }

    public static void a(K3 k3) {
        if (c == null) {
            c = new C1403lG();
        }
        c.b(k3);
    }

    public static int getStateForApplication() {
        synchronized (a) {
        }
        return 0;
    }

    public static boolean hasVisibleActivities() {
        getStateForApplication();
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.Runnable] */
    public static void registerThreadSafeNativeApplicationStateListener() {
        ThreadUtils.e(new Object());
    }
}
