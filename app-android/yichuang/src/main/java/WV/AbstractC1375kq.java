package WV;

import android.os.Trace;
import java.util.ArrayDeque;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1375kq {
    public static final AtomicReference a;
    public static final WeakHashMap b;
    public static final C1247iq c;
    public static final ArrayDeque d;
    public static final ArrayDeque e;
    public static final Object f;

    static {
        AbstractC0229Iv.j(5, "androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl");
        a = new AtomicReference(RK.j);
        b = new WeakHashMap();
        new C1247iq(1);
        c = new C1247iq(0);
        d = new ArrayDeque();
        e = new ArrayDeque();
        f = new Object();
    }

    public static GU a() {
        return (GU) c.get();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, WV.IU] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, WV.IU] */
    public static LV b(GU gu, LV lv) {
        LV lv2 = gu.b;
        if (lv2 == lv) {
            return lv;
        }
        if (lv2 == null) {
            gu.a = AbstractC1311jq.a();
        }
        if (gu.a) {
            if (lv2 != null) {
                if (lv != null) {
                    if (((E) lv2).a == lv && !JU.d(lv2)) {
                        Trace.endSection();
                    } else if (lv2 == ((E) lv).a && !JU.d(lv)) {
                        JU.a(lv);
                    }
                }
                JU.c(lv2, new Object());
            }
            if (lv != null) {
                JU.b(lv, new Object());
            }
        }
        if (lv2 == lv) {
            return lv;
        }
        gu.b = lv;
        return lv2;
    }
}
