package org.chromium.base;

import J.N;
import WV.AbstractC0655Zg;
import WV.C0529Uk;
import WV.C1670pR;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EarlyTraceEvent {
    public static volatile int a;
    public static ArrayList c;
    public static ArrayList d;
    public static final Object b = new Object();
    public static final ArrayList e = new ArrayList();
    public static final ArrayList f = new ArrayList();

    public static void a(String str, boolean z) {
        if (!c()) {
            return;
        }
        C0529Uk c0529Uk = new C0529Uk(str, true, z);
        synchronized (b) {
            try {
                if (!c()) {
                    return;
                }
                c.add(c0529Uk);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0529Uk c0529Uk = (C0529Uk) obj;
            boolean z = c0529Uk.a;
            boolean z2 = c0529Uk.b;
            if (z) {
                if (z2) {
                    N.VIJJO(2, c0529Uk.d, c0529Uk.e, c0529Uk.f, c0529Uk.c);
                } else {
                    N.VIJJO(0, c0529Uk.d, c0529Uk.e, c0529Uk.f, c0529Uk.c);
                }
            } else if (z2) {
                N.VIJJO(3, c0529Uk.d, c0529Uk.e, c0529Uk.f, c0529Uk.c);
            } else {
                N.VIJJO(1, c0529Uk.d, c0529Uk.e, c0529Uk.f, c0529Uk.c);
            }
        }
    }

    public static boolean c() {
        if (a == 1) {
            return true;
        }
        return false;
    }

    public static void d(String str, boolean z) {
        if (!c()) {
            return;
        }
        C0529Uk c0529Uk = new C0529Uk(str, false, z);
        synchronized (b) {
            try {
                if (!c()) {
                    return;
                }
                c.add(c0529Uk);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean getBackgroundStartupTracingFlag() {
        return false;
    }

    public static void setBackgroundStartupTracingFlag(boolean z) {
        C1670pR e2 = C1670pR.e();
        try {
            AbstractC0655Zg.a.edit().putBoolean("bg_startup_tracing", z).apply();
            e2.close();
        } catch (Throwable th) {
            try {
                e2.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }
}
