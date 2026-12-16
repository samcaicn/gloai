package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class D8 {
    public static void a(C1975uD c1975uD) {
        int i;
        int i2 = c1975uD.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            i = 0;
                        } else {
                            i = 5;
                        }
                    } else {
                        i = 4;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 2;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            i = 6;
        }
        int c = AbstractC2244yQ.c(i);
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            FW.a.d(c1975uD.m, c1975uD.g);
                            return;
                        }
                        return;
                    }
                    FW.a.e(c1975uD.h, c1975uD.g);
                    return;
                }
                FW.a.f(3, c1975uD.g, c1975uD.h, c1975uD.i, c1975uD.j, c1975uD.k);
                return;
            }
            FW.a.f(2, c1975uD.g, c1975uD.h, c1975uD.i, c1975uD.j, c1975uD.k);
            return;
        }
        int i3 = c1975uD.h;
        if (i3 != 0 && i3 != 1) {
            return;
        }
        C1039fc c1039fc = FW.a;
        String str = c1975uD.g;
        if (i3 == 0) {
            z = false;
        }
        c1039fc.b(str, z);
    }
}
