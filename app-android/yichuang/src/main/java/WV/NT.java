package WV;

import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class NT {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final C1273jE f;
    public static final C2247yT g;
    public static final C2247yT h;

    static {
        String str;
        int i = AbstractC1160hT.a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        a = str;
        b = AbstractC1095gT.a("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = AbstractC1160hT.a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = AbstractC1095gT.b(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = AbstractC1095gT.b(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(AbstractC1095gT.a("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = C1273jE.a;
        g = new C2247yT(0);
        h = new C2247yT(1);
    }
}
