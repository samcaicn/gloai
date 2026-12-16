package org.chromium.components.safe_browsing;

import J.N;
import WV.P8;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SafeBrowsingApiBridge {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static boolean c;
    public static P8 d;

    public static void enableVerifyApps(long j) {
        synchronized (a) {
            throw null;
        }
    }

    public static boolean ensureSafetyNetApiInitialized() {
        synchronized (a) {
            if (!c) {
                TraceEvent i = TraceEvent.i("SafeBrowsingApiBridge.initSafetyNetApiHandler", null);
                if (i != null) {
                    i.close();
                }
                c = true;
            }
        }
        return false;
    }

    public static void isVerifyAppsEnabled(long j) {
        synchronized (a) {
            throw null;
        }
    }

    public static boolean startAllowlistLookup(String str, int i) {
        synchronized (a) {
            TraceEvent i2 = TraceEvent.i("SafeBrowsingApiBridge.startAllowlistLookup", null);
            try {
                throw null;
            } catch (Throwable th) {
                if (i2 != null) {
                    try {
                        i2.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th;
            }
        }
    }

    public static void startUriLookupBySafeBrowsingApi(long j, String str, int[] iArr, int i) {
        synchronized (b) {
            try {
                P8 p8 = d;
                if (p8 == null) {
                    if (j != -1) {
                        N.VIIIJJO(0, 5, 0, 0, j, 0L, new int[0]);
                    }
                } else {
                    p8.a(j, str, iArr, i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
